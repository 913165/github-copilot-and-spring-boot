package com.cityshop;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.config.TopicBuilder;

@SpringBootApplication
public class CityShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityShopApplication.class, args);
    }

    @Bean
    public NewTopic ordersTopic() {
        return TopicBuilder.name("orders").partitions(3).build();
    }
}
