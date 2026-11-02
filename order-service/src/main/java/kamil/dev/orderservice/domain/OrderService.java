package kamil.dev.orderservice.domain;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import jakarta.persistence.EntityNotFoundException;
import kamil.dev.api.http.order.OrderStatus;
import kamil.dev.api.http.payment.PaymentCreateDTO;
import kamil.dev.api.http.payment.PaymentStatus;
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

        // TODO: send message to Kafka

        return this.repository.save(entity);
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
}
