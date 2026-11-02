package kamil.dev.api.http.payment;

import java.math.BigDecimal;

/**
 * PaymentDTO
 */
public record PaymentDTO(
        Long id,
        PaymentStatus status,
        Long orderId,
        BigDecimal amount,
        PaymentMethod method) {
}
