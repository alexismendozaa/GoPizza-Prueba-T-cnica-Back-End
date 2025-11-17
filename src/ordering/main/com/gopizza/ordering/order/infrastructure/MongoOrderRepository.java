package com.gopizza.ordering.order.infrastructure;

import com.gopizza.ordering.order.domain.Order;
import com.gopizza.ordering.order.domain.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Repository
public class MongoOrderRepository implements OrderRepository {

    private final MongoTemplate mongoTemplate;
    private static final String COLLECTION_NAME = "orders";

    @Override
    public Order save(Order order) {
        return mongoTemplate.save(order, COLLECTION_NAME);
    }

    @Override
    public Order search(String id) {
        Query query = new Query(Criteria.where("_id").is(id));

        return mongoTemplate.findOne(query, Order.class, COLLECTION_NAME);
    }

    @Override
    public List<Order> searchAll() {
        return mongoTemplate.findAll(Order.class, COLLECTION_NAME);
    }
}