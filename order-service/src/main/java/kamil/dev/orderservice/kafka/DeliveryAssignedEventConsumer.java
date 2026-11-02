package kamil.dev.orderservice.kafka;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;

import kamil.dev.api.kafka.DeliveryAssignedEvent;
import kamil.dev.orderservice.domain.OrderService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * DeliveryAssignedEventConsumer
 */
@Slf4j
@EnableKafka
@Configuration
@AllArgsConstructor
public class DeliveryAssignedEventConsumer {

    private final OrderService service;

    @KafkaListener(topics = "${delivery-assigned-topic}", containerFactory = "deliveryAssignedEventListenerFactory")
    public void listen(DeliveryAssignedEvent event) {
        log.info("Received delivery assigned event: {}", event);

        this.service.processDeliveryAssigned(event);
    }
}
