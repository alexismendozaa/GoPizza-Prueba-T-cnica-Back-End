package com.gopizza.production.pizza.application.create;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gopizza.shared.domain.order.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreatePizzasOnOrderCreated {

    private final ObjectMapper mapper;
    private final CreatePizza createPizza;

    @RabbitListener(queues = "order.created")
    public void on(String json) throws JsonProcessingException {
        var event = mapper.readValue(json, OrderCreatedEvent.class);

        for (var orderPizza : event.pizzas()) {
            createPizza.execute(event.id(), orderPizza);
        }
    }
}
