package kamil.dev.api.http.order;

import java.math.BigDecimal;

public record OrderItemDTO(
        Long id,
        Long productId,
        Long quantity,
        BigDecimal priceOnPurchase) {
}
