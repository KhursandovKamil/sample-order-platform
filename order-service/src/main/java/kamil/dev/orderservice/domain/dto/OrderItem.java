package kamil.dev.orderservice.domain.dto;

import java.math.BigDecimal;

/**
 * OrderItem
 */
public record OrderItem(
        Long id,
        Order order,
        Long itemId,
        Long quantity,
        BigDecimal priceOnPurchase) {
}
