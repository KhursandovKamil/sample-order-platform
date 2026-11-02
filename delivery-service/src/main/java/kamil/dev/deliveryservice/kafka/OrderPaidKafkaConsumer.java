package kamil.dev.deliveryservice.kafka;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.annotation.KafkaListener;

import kamil.dev.api.kafka.OrderPaidEvent;
import kamil.dev.deliveryservice.domain.DeliveryService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * OrderPaidKafkaConsumer
 */
@Slf4j
@EnableKafka
@Configuration
@AllArgsConstructor
public class OrderPaidKafkaConsumer {

    private final DeliveryService service;

    @KafkaListener(topics = "${order-paid-topic}", containerFactory = "orderPaidEventListenerFactory")
    public void listen(OrderPaidEvent event) {
        log.info("Received order paid event: {}", event);
        this.service.processOrderPaid(event);
    }
}
