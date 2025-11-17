package com.gopizza.production.pizza.application.create;

import com.gopizza.production.pizza.domain.Pizza;
import com.gopizza.production.pizza.domain.PizzaRepository;
import com.gopizza.shared.domain.pizza.PizzaSize;
import com.gopizza.shared.domain.pizza.PizzaType;
import com.gopizza.shared.domain.pizza.PizzaCreatedEvent;
import com.gopizza.shared.application.RabbitPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@RequiredArgsConstructor
@Service
public class CreatePizzaUseCase {

    private final PizzaRepository pizzaRepository;
    private final RabbitPublisher rabbitPublisher;
    private static final int BASE_PREP_SECONDS = 5;

    public void execute(String orderId, String pizzaId, PizzaType type, PizzaSize size) {

        try {
            System.out.println("🍕 [Production] Preparing " + type.name() + ". Waiting " + BASE_PREP_SECONDS + " seconds.");
            Thread.sleep(BASE_PREP_SECONDS * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Pizza preparation interrupted", e);
        }

        Pizza pizza = Pizza.create(pizzaId, orderId, type, size, 0);

        pizza.setCreationTimeMinutes(BASE_PREP_SECONDS);

        pizzaRepository.save(pizza);

        PizzaCreatedEvent event = PizzaCreatedEvent.from(
                pizza.id(),
                pizza.orderId(),
                pizza.type(),
                pizza.size(),
                Instant.now()
        );
        rabbitPublisher.publish(event);

        System.out.println("[Produccion] Pizza " + pizzaId.substring(0, 4) + " finalizada. Evento publicado.");
    }
}