package kamil.dev.orderservice.api;

import jakarta.validation.constraints.NotNull;
import kamil.dev.api.http.payment.PaymentMethod;

/**
 * OrderPaymentDTO
 */
public record OrderPaymentDTO(
        @NotNull PaymentMethod paymentMethod) {
}
