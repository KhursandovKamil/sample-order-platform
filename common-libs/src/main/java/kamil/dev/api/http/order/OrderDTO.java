package kamil.dev.api.http.order;

import java.math.BigDecimal;
import java.util.Set;

import kamil.dev.api.OrderStatus;

public record OrderDTO(
        Long id,
        Long customerId,
        String address,
        BigDecimal totalAmount,
        String courierName,
        Integer etaMinutes,
        OrderStatus status,
        Set<OrderItemDTO> items) {
}
