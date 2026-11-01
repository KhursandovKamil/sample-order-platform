package kamil.dev.orderservice.domain;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import kamil.dev.api.http.order.OrderStatus;
import kamil.dev.api.http.order.OrderCreateDTO;
import kamil.dev.orderservice.domain.db.OrderEntity;
import kamil.dev.orderservice.domain.db.OrderEntityMapper;
import kamil.dev.orderservice.domain.db.OrderItemEntity;
import kamil.dev.orderservice.domain.db.OrderRepository;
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

    public void pay(Long id) {
        log.info("TODO pay the order, id={}", id);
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
