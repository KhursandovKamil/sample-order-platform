package kamil.dev.orderservice.domain.dto;

import java.math.BigDecimal;
import java.util.Set;

/**
 * OrderCreatePayload
 */
public record OrderCreatePayload(
        Long customerId,
        String address,
        Set<OrderCreateItem> items,
        BigDecimal totalAmount) {
}
