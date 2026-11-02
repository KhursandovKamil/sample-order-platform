package kamil.dev.api.http.payment;

/**
 * PaymentDTO
 */
public record PaymentDTO(
        Long id,
        Long orderId,
        Long amount,
        PaymentMethod method) {
}
