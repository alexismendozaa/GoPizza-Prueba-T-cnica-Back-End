package com.gopizza.production.pizza.infrastructure;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("productionRabbitMQConfig")
public class RabbitMQConfig {

    public static final String GOPZ_EXCHANGE = "gopizza.events";
    public static final String ORDER_CREATED_QUEUE = "production.order.created";
    public static final String ORDER_CREATED_ROUTING_KEY = "order.created";

    @Bean
    public Queue orderCreatedQueue() {
        return new Queue(ORDER_CREATED_QUEUE, true);
    }

    @Bean
    public Binding orderCreatedBinding(Queue orderCreatedQueue, TopicExchange exchange) {
        return BindingBuilder.bind(orderCreatedQueue)
                .to(exchange)
                .with(ORDER_CREATED_ROUTING_KEY);
    }
}