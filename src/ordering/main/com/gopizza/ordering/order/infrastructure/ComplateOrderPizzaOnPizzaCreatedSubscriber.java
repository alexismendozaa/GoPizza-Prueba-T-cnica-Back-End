package com.gopizza.ordering.order.infrastructure;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gopizza.ordering.order.application.complete.CompletePizzaInOrderUseCase;
import com.gopizza.shared.domain.pizza.PizzaCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class ComplateOrderPizzaOnPizzaCreatedSubscriber {

    private final CompletePizzaInOrderUseCase completeOrderPizzaUseCase;
    private final ObjectMapper mapper;


    @RabbitListener(queues = "ordering.pizza.created")
    public void onPizzaCreated(String jsonEvent) {

        try {
            PizzaCreatedEvent event = mapper.readValue(jsonEvent, PizzaCreatedEvent.class);

            System.out.println(" [Suscriptor que realizó el pedido] Recibió la pizza. Evento completado para la pizza: " + event.id().substring(0, 4));

            completeOrderPizzaUseCase.execute(
                    event.orderId(),
                    event.id()
            );

        } catch (JsonProcessingException e) {
            System.err.println("Error al deserializar PizzaCreatedEvent: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al ejecutar CompleteOrderPizzaUseCase: " + e.getMessage());
        }
    }
}