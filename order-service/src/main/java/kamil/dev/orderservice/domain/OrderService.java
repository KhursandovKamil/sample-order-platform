package kamil.dev.orderservice.domain;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.persistence.EntityNotFoundException;
import kamil.dev.api.http.order.OrderStatus;
import kamil.dev.api.http.payment.PaymentCreateDTO;
import kamil.dev.api.http.payment.PaymentDTO;
import kamil.dev.api.http.payment.PaymentStatus;
import kamil.dev.api.kafka.DeliveryAssignedEvent;
import kamil.dev.api.kafka.OrderPaidEvent;
import kamil.dev.api.http.order.OrderCreateDTO;
import kamil.dev.orderservice.api.OrderPaymentDTO;
import kamil.dev.orderservice.domain.db.OrderEntity;
import kamil.dev.orderservice.domain.db.OrderEntityMapper;
import kamil.dev.orderservice.domain.db.OrderItemEntity;
import kamil.dev.orderservice.domain.db.OrderRepository;
import kamil.dev.orderservice.external.PaymentHttpClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * OrderService
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository repository;
    private final OrderEntityMapper mapper;
    private final PaymentHttpClient paymentHttpClient;
    private final KafkaTemplate<Long, OrderPaidEvent> kafkaOrderPaidEventProducer;

    @Value("${order-paid-topic}")
    private String orderPaidTopic;

    public OrderEntity create(OrderCreateDTO payload) {
        log.info("create order");

        OrderEntity entity = this.mapper.toEntity(payload);
        BigDecimal totalPrice = this.calculateTotalPriceForOrder(entity);

        entity.setTotalPrice(totalPrice);
        entity.setStatus(OrderStatus.PENDING_PAYMENT);

        return this.repository.save(entity);
    }

    public OrderEntity getById(Long id) {
        return this.repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found: " + id));
    }

    public OrderEntity pay(Long id, OrderPaymentDTO orderPaymentDTO) {
        log.info("Pay the order, id={}, dto={}", id, orderPaymentDTO);

        var entity = this.getById(id);

        if (!entity.getStatus().equals(OrderStatus.PENDING_PAYMENT)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_ACCEPTABLE,
                    "Order must be in status PENDING_PAYMENT");
        }

        log.info("Payment creation request");

        var response = this.paymentHttpClient.createPayment(PaymentCreateDTO.builder()
                .orderId(id)
                .amount(entity.getTotalPrice())
                .method(orderPaymentDTO.paymentMethod())
                .build());

        log.info("Payment creation response: {}", response);

        var status = response.status().equals(PaymentStatus.PAID)
                ? OrderStatus.PAYMENT_PAID
                : OrderStatus.PAYMENT_FAILED;

        entity.setStatus(status);

        var saved = this.repository.save(entity);

        if (status.equals(OrderStatus.PAYMENT_PAID)) {
            this.sendOrderPaidEvent(saved, response);
        }

        return saved;
    }

    private void sendOrderPaidEvent(
            OrderEntity entity,
            PaymentDTO paymentDTO) {
        this.kafkaOrderPaidEventProducer.send(
                orderPaidTopic,
                entity.getId(),
                OrderPaidEvent.builder()
                        .orderId(entity.getId())
                        .address(entity.getAddress())
                        .paymentId(paymentDTO.id())
                        .amount(entity.getTotalPrice())
                        .paymentMethod(paymentDTO.method())
                        .build())
                .thenAccept(result -> {
                    log.info("Order Paid event sent: id={}", entity.getId());
                });
    }

    public void processDeliveryAssigned(DeliveryAssignedEvent event) {
        var order = this.getById(event.orderId());

        if (!order.getStatus().equals(OrderStatus.PAYMENT_PAID)) {
            processIncorrectDeliveryState(order);
            return;
        }

        order.setStatus(OrderStatus.DELIVERY_ASSIGNED);
        order.setCourierName(event.courierName());
        order.setEtaMinutes(event.etaMinutes());

        repository.save(order);

        log.info("Order delivery assigned processed: orderId={}", order.getId());
    }

    private BigDecimal calculateTotalPriceForOrder(OrderEntity entity) {
        log.info("calculateTotalPriceForOrder: items={}", entity.getOrderItems());

        BigDecimal totalPrice = BigDecimal.ZERO;

        for (OrderItemEntity item : entity.getOrderItems()) {
            // TODO: retrieve from product-service
            var randomPrice = ThreadLocalRandom.current().nextDouble(100, 5000);
            item.setPriceOnPurchase(BigDecimal.valueOf(randomPrice));

            totalPrice = item.getPriceOnPurchase()
                    .multiply(BigDecimal.valueOf(item.getQuantity()))
                    .add(totalPrice);
        }

        return totalPrice;
    }

    private void processIncorrectDeliveryState(OrderEntity order) {
        if (order.getStatus().equals(OrderStatus.DELIVERY_ASSIGNED)) {
            log.info("Order delivery already processed: orderId={}", order.getId());
            return;
        }

        log.error("Trying to assign delivery but order have incorrect state: state={}", order.getId());
    }
}
