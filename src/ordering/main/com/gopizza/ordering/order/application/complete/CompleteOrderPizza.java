package com.gopizza.ordering.order.application.complete;

import org.springframework.stereotype.Service;

import com.gopizza.ordering.order.domain.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompleteOrderPizza {

    private final OrderRepository repository;

    public void execute(String orderId, String pizzaId) {
        var order = repository.search(orderId);
        if (order == null) return;

        order.completePizza(pizzaId);
        repository.save(order);
    }
}
