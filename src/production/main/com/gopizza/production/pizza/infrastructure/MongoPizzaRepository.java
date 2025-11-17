package com.gopizza.production.pizza.infrastructure;

import com.gopizza.production.pizza.domain.Pizza;
import com.gopizza.production.pizza.domain.PizzaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@RequiredArgsConstructor
@Repository
public class MongoPizzaRepository implements PizzaRepository {

    private final MongoTemplate mongoTemplate;
    private static final String COLLECTION_NAME = "pizzas";

    @Override
    public Pizza save(Pizza pizza) {
        return mongoTemplate.save(pizza, COLLECTION_NAME);
    }

    @Override
    public Pizza search(String id) {
        Query query = new Query(Criteria.where("_id").is(id));
        return mongoTemplate.findOne(query, Pizza.class, COLLECTION_NAME);
    }

    @Override
    public List<Pizza> searchAll() {
        return mongoTemplate.findAll(Pizza.class, COLLECTION_NAME);
    }
}