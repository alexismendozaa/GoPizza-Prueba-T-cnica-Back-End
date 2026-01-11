package com.gopizza.apps.shared;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    Queue orderCreatedQueue() {
        return new Queue("order.created", true);
    }

    @Bean
    Queue pizzaCreatedQueue() {
        return new Queue("pizza.created", true);
    }

    @Bean
    Queue orderCompletedQueue() {
        return new Queue("order.completed", true);
    }
}
