package ru.alex3koval.fileService.configuration.di.appImplModule.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.util.function.Function;

@Configuration
public class KafkaClientConfiguration {
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Event> kafkaListenerContainerFactory(
        ConsumerFactory<String, Event> consumerFactory
    ) {
        ConcurrentKafkaListenerContainerFactory<String, Event> factory = new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(consumerFactory);
        return factory;
    }

    @Bean("onEventHasBeenProcessedHandler")
    Function<String, Mono<?>> onEventHasBeenProcessedHandler(
        EventRepository<Long> transactionalOutboxRepository
    ) {
        return id -> transactionalOutboxRepository.updateStatus(
            Long.parseLong(id),
            EventStatus.CONFIRMED
        );
    }

    @Bean
    EventListenerManager eventListenerManager(
        ConcurrentKafkaListenerContainerFactory<String, Event> containerFactory,
        ObjectMapper objectMapper,
        @Qualifier("onEventHasBeenProcessedHandler") Function<String, Mono<?>> onEventHasBeenProcessedHandler
    ) {
        return new EventListenerManager(containerFactory, objectMapper, onEventHasBeenProcessedHandler);
    }
}
