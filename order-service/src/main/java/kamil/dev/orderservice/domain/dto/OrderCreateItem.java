package kamil.dev.orderservice.domain.dto;

import java.math.BigDecimal;

/**
 * OrderCreateItem
 */
public record OrderCreateItem(
        Long itemId,
        Long quantity,
        BigDecimal priceOnPurchase) {
}
