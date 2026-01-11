package com.gopizza.ordering.order.infrastructure.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SpringDataOrderMongoRepository extends MongoRepository<OrderDocument, String> {}
