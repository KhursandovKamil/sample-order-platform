package kamil.dev.api.http.order;

import java.math.BigDecimal;
import java.util.Set;

public record OrderDTO(
        Long id,
        Long customerId,
        String address,
        BigDecimal totalPrice,
        String courierName,
        Integer etaMinutes,
        OrderStatus status,
        Set<OrderItemDTO> orderItems) {
}
