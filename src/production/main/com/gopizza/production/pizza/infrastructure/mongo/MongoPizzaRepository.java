package com.gopizza.production.pizza.infrastructure.mongo;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.gopizza.production.pizza.domain.Pizza;
import com.gopizza.production.pizza.domain.PizzaRepository;

import lombok.RequiredArgsConstructor;

@Repository
@Primary
@RequiredArgsConstructor
public class MongoPizzaRepository implements PizzaRepository {

    private final SpringDataPizzaMongoRepository mongo;

    @Override
    public Pizza save(Pizza pizza) {
        mongo.save(toDoc(pizza));
        return pizza;
    }

    @Override
    public Pizza search(String id) {
        return mongo.findById(id).map(this::toDomain).orElse(null);
    }

    @Override
    public List<Pizza> searchAll() {
        return mongo.findAll().stream().map(this::toDomain).toList();
    }

    private PizzaDocument toDoc(Pizza p) {
        return new PizzaDocument(
                p.id(),
                p.orderId(),
                p.type(),
                p.size(),
                p.ingredients(),
                p.creationTimeMinutes(),
                p.createdAt()
        );
    }

    private Pizza toDomain(PizzaDocument d) {
        return new Pizza(
                d.id,
                d.orderId,
                d.type,
                d.size,
                d.ingredients,
                d.creationTimeMinutes,
                d.createdAt
        );
    }
}
