package com.gopizza.production.pizza.domain;

import java.time.Instant;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.gopizza.shared.domain.pizza.PizzaIngredient;
import com.gopizza.shared.domain.pizza.PizzaIngredientsMapper;
import com.gopizza.shared.domain.pizza.PizzaSize;
import com.gopizza.shared.domain.pizza.PizzaType;

@Document(collection = "pizzas")
public class Pizza {

    @Id
    private String id;
    private String orderId;
    private PizzaType type;
    private PizzaSize size;
    private List<PizzaIngredient> ingredients;
    private int creationTimeMinutes;
    private Instant createdAt;


    public Pizza(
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
        // nota: si ingredients es nulo por ej. al deserializar se inicializa para evitar NPE
        this.ingredients = ingredients == null ? List.of() : ingredients;
        this.creationTimeMinutes = creationTimeMinutes;
        this.createdAt = createdAt;
    }

    public static Pizza create(
            String id,
            String orderId,
            PizzaType type,
            PizzaSize size,
            int creationTimeMinutes
    ) {
        return new Pizza(
                id,
                orderId,
                type,
                size,
                PizzaIngredientsMapper.generate(type),
                creationTimeMinutes,
                Instant.now()
        );
    }

    public void setCreationTimeMinutes(int creationTimeMinutes) {
        this.creationTimeMinutes = creationTimeMinutes;
    }

    // --- Getters (Accessors) ---
    public String id() {
        return id;
    }

    public String orderId() {
        return orderId;
    }

    public PizzaType type() {
        return type;
    }

    public PizzaSize size() {
        return size;
    }

    public List<PizzaIngredient> ingredients() {
        return ingredients;
    }

    public int creationTimeMinutes() {
        return creationTimeMinutes;
    }

    public Instant createdAt() {
        return createdAt;
    }

}