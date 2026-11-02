package kamil.dev.deliveryservice.domain;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import kamil.dev.api.kafka.DeliveryAssignedEvent;
import kamil.dev.api.kafka.OrderPaidEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * DeliveryService
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryEntityRepository repository;
    private final KafkaTemplate<Long, DeliveryAssignedEvent> kafkaTemplate;

    @Value("${delivery-assigned-topic}")
    private String deliveryAssignedTopic;

    public void processOrderPaid(OrderPaidEvent event) {
        log.info("Process order paid: {}", event);

        var orderId = event.orderId();
        var found = repository.findByOrderId(orderId);

        if (found.isPresent()) {
            log.info("Order delivery was already assigned: delivery={}", found.get());
            return;
        }

        var assignedDelivery = this.assignDelivery(orderId);

        this.sendDeliveryAssignedEvent(assignedDelivery);
    }

    private DeliveryEntity assignDelivery(Long orderId) {
        var entity = new DeliveryEntity();

        entity.setOrderId(orderId);
        entity.setCourierName("courier-" + ThreadLocalRandom.current().nextInt(100));
        entity.setEtaMinutes(ThreadLocalRandom.current().nextInt(10, 45));

        log.info("saved order delivery was assigned: delivery={}", entity);

        return this.repository.save(entity);
    }

    private void sendDeliveryAssignedEvent(DeliveryEntity assignedDelivery) {
        log.info("send delivery assigned event: {}", assignedDelivery);
        kafkaTemplate.send(
                deliveryAssignedTopic,
                assignedDelivery.getOrderId(),
                DeliveryAssignedEvent.builder()
                        .courierName(assignedDelivery.getCourierName())
                        .orderId(assignedDelivery.getOrderId())
                        .etaMinutes(assignedDelivery.getEtaMinutes())
                        .build())
                .thenAccept(result -> {
                    log.info("delivery assigned event sent: deliveryId={}",
                            assignedDelivery.getId());
                });
    }
}
