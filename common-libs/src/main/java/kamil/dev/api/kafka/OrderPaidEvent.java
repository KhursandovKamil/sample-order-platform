package kamil.dev.api.kafka;

import java.math.BigDecimal;

import kamil.dev.api.http.payment.PaymentMethod;
import lombok.Builder;

/**
 * OrderPaidEvent
 */
@Builder
public record OrderPaidEvent(
        Long orderId,
        String address,
        Long paymentId,
        BigDecimal amount,
        PaymentMethod paymentMethod) {
}
