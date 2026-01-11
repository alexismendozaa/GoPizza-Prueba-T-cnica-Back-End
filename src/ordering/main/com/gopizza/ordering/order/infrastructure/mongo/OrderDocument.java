package com.gopizza.ordering.order.infrastructure.mongo;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.gopizza.shared.domain.order.OrderPizza;
import com.gopizza.shared.domain.order.OrderStatus;

@Document("orders")
public class OrderDocument {

    @Id
    public String id;

    public OrderStatus status;
    public List<OrderPizza> pizzas;
    public double total;
    public Instant createdAt;
    public Instant completedAt;

    public OrderDocument() {}

    public OrderDocument(
            String id,
            OrderStatus status,
            List<OrderPizza> pizzas,
            double total,
            Instant createdAt,
            Instant completedAt
    ) {
        this.id = id;
        this.status = status;
        this.pizzas = pizzas;
        this.total = total;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
    }
}
