package com.gopizza.ordering.order.application.complete;

import com.gopizza.ordering.order.domain.Order;
import com.gopizza.ordering.order.domain.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CompletePizzaInOrderUseCase {

    private final OrderRepository orderRepository;

    public void execute(String orderId, String pizzaId) {
        Order order = orderRepository.search(orderId);

        if (order == null) {
            System.err.println("🚨 Order not found: " + orderId);
            return;
        }

        order.completePizza(pizzaId);

        orderRepository.save(order);

        System.out.println("Orden de Pizza " + pizzaId.substring(0, 4) +
                " completada. Orden " + orderId.substring(0, 4) + " estado: " + order.status());
    }
}