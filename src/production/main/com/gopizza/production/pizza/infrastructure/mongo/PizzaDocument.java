package com.gopizza.production.pizza.infrastructure.mongo;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.gopizza.shared.domain.pizza.PizzaIngredient;
import com.gopizza.shared.domain.pizza.PizzaSize;
import com.gopizza.shared.domain.pizza.PizzaType;

@Document("pizzas")
public class PizzaDocument {

    @Id
    public String id;

    public String orderId;
    public PizzaType type;
    public PizzaSize size;
    public List<PizzaIngredient> ingredients;
    public int creationTimeMinutes;
    public Instant createdAt;

    public PizzaDocument() {}

    public PizzaDocument(
            String id,
            String orderId,
            PizzaType type,
            PizzaSize size,
            List<PizzaIngredient> ingredients,
            int creationTimeMinutes,
            Instant createdAt
    ) {
        this.id = id;
        this.orderId = orderId;
        this.type = type;
        this.size = size;
        this.ingredients = ingredients;
        this.creationTimeMinutes = creationTimeMinutes;
        this.createdAt = createdAt;
    }
}
