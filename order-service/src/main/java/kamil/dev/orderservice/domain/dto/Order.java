package kamil.dev.orderservice.domain.dto;

import java.math.BigDecimal;
import java.util.Set;

import kamil.dev.orderservice.domain.OrderStatus;

/**
 * Order
 */
public record Order(
        Long id,
        Long customerId,
        String address,
        BigDecimal totalAmount,
        String courierName,
        Integer etaMinutes,
        OrderStatus status,
        Set<OrderItem> items) {
}
