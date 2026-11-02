package kamil.dev.orderservice.kafka;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.LongDeserializer;
import org.apache.kafka.common.serialization.LongSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;
import org.springframework.kafka.support.serializer.JacksonJsonSerializer;

import kamil.dev.api.kafka.DeliveryAssignedEvent;
import kamil.dev.api.kafka.OrderPaidEvent;
import tools.jackson.databind.json.JsonMapper;

/**
 * KafkaConfiguration
 */
@Configuration
public class KafkaConfiguration {
    @Bean
    DefaultKafkaProducerFactory<Long, OrderPaidEvent> orderPaidEventProducerFactory(JsonMapper jsonMapper) {
        Map<String, Object> configProperties = new HashMap<>();

        configProperties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");

        JacksonJsonSerializer<OrderPaidEvent> serializer = new JacksonJsonSerializer<>(jsonMapper);

        serializer.setAddTypeInfo(false);

        return new DefaultKafkaProducerFactory<>(
                configProperties,
                new LongSerializer(),
                serializer);
    }

    @Bean
    KafkaTemplate<Long, OrderPaidEvent> orderPaidEventKafkaTemplate(
            DefaultKafkaProducerFactory<Long, OrderPaidEvent> orderPaidEventProducerFactory) {
        return new KafkaTemplate<>(orderPaidEventProducerFactory);
    }

    @Bean
    public ConsumerFactory<Long, DeliveryAssignedEvent> deliveryAssignedEventConsumerFactory(JsonMapper jsonMapper) {
        Map<String, Object> configProperties = new HashMap<>();

        configProperties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProperties.put(ConsumerConfig.GROUP_ID_CONFIG, "delivery-service-group");

        JacksonJsonDeserializer<DeliveryAssignedEvent> deserializer = new JacksonJsonDeserializer<>(
                DeliveryAssignedEvent.class,
                jsonMapper);

        deserializer.setUseTypeHeaders(false);

        return new DefaultKafkaConsumerFactory<>(
                configProperties,
                new LongDeserializer(),
                new ErrorHandlingDeserializer<>(deserializer));
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, DeliveryAssignedEvent> deliveryAssignedEventListenerFactory(
            ConsumerFactory<Long, DeliveryAssignedEvent> consumerFactory) {
        var containerFactory = new ConcurrentKafkaListenerContainerFactory<Long, DeliveryAssignedEvent>();

        containerFactory.setConcurrency(1);
        containerFactory.setConsumerFactory(consumerFactory);

        return containerFactory;
    }
}
