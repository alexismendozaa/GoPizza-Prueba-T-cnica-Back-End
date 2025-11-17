package com.gopizza.production.pizza.infrastructure;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gopizza.production.pizza.application.create.CreatePizzaUseCase;
// CORREGIDO: Importar OrderCreatedEvent desde la ruta del dominio compartido
import com.gopizza.shared.domain.order.OrderCreatedEvent;
import com.gopizza.shared.domain.pizza.PizzaSize;
import com.gopizza.shared.domain.pizza.PizzaType;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RequiredArgsConstructor
@Component
public class CreatePizzaOnOrderCreatedSubscriber {

    private final CreatePizzaUseCase createPizzaUseCase;
    private final ObjectMapper objectMapper;
    private final ExecutorService executorService = Executors.newCachedThreadPool();

    @RabbitListener(queues = "production.order.created")
    public void onOrderCreated(String json) {

        try {
            OrderCreatedEvent event = objectMapper.readValue(json, OrderCreatedEvent.class);

            System.out.println("[Producción] Pedido recibido " + event.id().substring(0, 4) +
                    ". Iniciando la producción simultánea para " + event.pizzas().size() + " pizzas.");

            event.pizzas().forEach(pizzaDetail -> {

                executorService.submit(() -> {
                    try {
                        PizzaType type = PizzaType.CHEESE;
                        PizzaSize size = PizzaSize.MEDIUM;

                        createPizzaUseCase.execute(
                                event.id(),
                                pizzaDetail.id(),
                                type,
                                size
                        );
                    } catch (Exception e) {
                        System.err.println("Error al procesar el pedido de pizza" + event.id() + ": " + e.getMessage());
                    }
                });
            });
        } catch (JsonProcessingException e) {
            System.err.println("Error deserializando OrderCreatedEvent: " + e.getMessage());
        }
    }
}