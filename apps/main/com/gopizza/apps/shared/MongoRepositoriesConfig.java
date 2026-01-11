package com.gopizza.apps.shared;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@Configuration
@EnableMongoRepositories(basePackages = {
        "com.gopizza.ordering.order.infrastructure.mongo",
        "com.gopizza.production.pizza.infrastructure.mongo"
})
public class MongoRepositoriesConfig {}
