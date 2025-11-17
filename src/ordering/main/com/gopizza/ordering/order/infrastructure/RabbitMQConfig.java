package com.gopizza.ordering.order.infrastructure;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration("orderingRabbitMQConfig")
public class RabbitMQConfig {

    public static final String PIZZA_CREATED_QUEUE = "ordering.pizza.created";
    public static final String GOPZ_EXCHANGE = "gopizza.events";
    public static final String PIZZA_CREATED_ROUTING_KEY = "pizza.created";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(GOPZ_EXCHANGE);
    }

    @Bean
    public Queue pizzaCreatedQueue() {
        return new Queue(PIZZA_CREATED_QUEUE, true);
    }

    @Bean
    public Binding pizzaCreatedBinding(Queue pizzaCreatedQueue, TopicExchange exchange) {
        return BindingBuilder.bind(pizzaCreatedQueue)
                .to(exchange)
                .with(PIZZA_CREATED_ROUTING_KEY);
    }
}