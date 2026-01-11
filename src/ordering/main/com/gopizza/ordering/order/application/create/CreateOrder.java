package com.gopizza.ordering.order.application.create;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gopizza.ordering.order.domain.Order;
import com.gopizza.ordering.order.domain.OrderRepository;
import com.gopizza.shared.application.RabbitPublisher;
import com.gopizza.shared.domain.order.OrderCreatedEvent;
import com.gopizza.shared.domain.order.OrderPizza;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreateOrder {

    private final OrderRepository repository;
    private final RabbitPublisher publisher;

    public void execute(String id, List<OrderPizza> pizzas) {
        var order = Order.create(id, pizzas);
        repository.save(order);
        publisher.publish(OrderCreatedEvent.from(order.id(), order.items()));
    }
}
