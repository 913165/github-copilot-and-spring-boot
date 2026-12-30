package com.citymail;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class ErrorConfig {

    @Bean
    public NewTopic ordersDlt() {
        return TopicBuilder.name("orders-dlt").partitions(3).build();
    }

    @Bean
    public DefaultErrorHandler errorHandler(
            KafkaTemplate<Object, Object> kafka) {
        return new DefaultErrorHandler(
                new DeadLetterPublishingRecoverer(kafka),
                new FixedBackOff(1_000, 2));
    }

    @KafkaListener(topics = "orders-dlt", groupId = "mail-problems")
    public void onProblem(OrderPlaced order) {
        Show.line("PLEASE LOOK: no mail for order " + order.number());
    }
}
