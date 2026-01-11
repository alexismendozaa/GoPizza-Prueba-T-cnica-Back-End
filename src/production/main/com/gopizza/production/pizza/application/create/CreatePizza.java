package com.gopizza.production.pizza.application.create;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.stereotype.Service;

import com.gopizza.production.pizza.domain.Pizza;
import com.gopizza.production.pizza.domain.PizzaRepository;
import com.gopizza.shared.application.RabbitPublisher;
import com.gopizza.shared.domain.order.OrderPizza;
import com.gopizza.shared.domain.pizza.PizzaCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CreatePizza {

    private final PizzaRepository repository;
    private final RabbitPublisher publisher;

    public void execute(String orderId, OrderPizza orderPizza) {
        // Simula tiempo real (segundos)
        int seconds = ThreadLocalRandom.current().nextInt(2, 8);

        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        // El README pide guardar el mismo valor en creationTimeMinutes
        var pizza = Pizza.create(
                orderPizza.id(),   //  id de la pizza = id del item de la orden
                orderId,
                orderPizza.type(),
                orderPizza.size(),
                seconds
        );

        repository.save(pizza);

        publisher.publish(PizzaCreatedEvent.from(
                pizza.id(),
                pizza.orderId(),
                pizza.type(),
                pizza.size(),
                pizza.createdAt()
        ));
    }
}
