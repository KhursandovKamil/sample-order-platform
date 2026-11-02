package kamil.dev.api.kafka;

import lombok.Builder;

/**
 * DeliveryAssignedEvent
 */
@Builder
public record DeliveryAssignedEvent(
        Long orderId,
        String courierName,
        Integer etaMinutes) {
}
