package com.gopizza.production.pizza.infrastructure.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataPizzaMongoRepository extends MongoRepository<PizzaDocument, String> {}
