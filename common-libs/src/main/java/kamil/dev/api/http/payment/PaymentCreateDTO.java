package kamil.dev.api.http.payment;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;

/**
 * PaymentCreateDTO
 */
@Builder
public record PaymentCreateDTO(
        @NotNull Long orderId,
        @NotNull @Positive BigDecimal amount,
        @NotNull PaymentMethod method) {
}
