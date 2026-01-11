package com.gopizza.ordering.order.infrastructure.mongo;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import com.gopizza.ordering.order.domain.Order;
import com.gopizza.ordering.order.domain.OrderRepository;

import lombok.RequiredArgsConstructor;

@Repository
@Primary
@RequiredArgsConstructor
public class MongoOrderRepository implements OrderRepository {

    private final SpringDataOrderMongoRepository mongo;

    @Override
    public Order save(Order order) {
        mongo.save(toDoc(order));
        return order;
    }

    @Override
    public Order search(String id) {
        return mongo.findById(id).map(this::toDomain).orElse(null);
    }

    @Override
    public List<Order> searchAll() {
        return mongo.findAll().stream().map(this::toDomain).toList();
    }

    private OrderDocument toDoc(Order o) {
        return new OrderDocument(
                o.id(),
                o.status(),
                o.items(),
                o.total(),
                o.createdAt(),
                o.completedAt()
        );
    }

    private Order toDomain(OrderDocument d) {
        return new Order(
                d.id,
                d.status,
                d.pizzas,
                d.createdAt,
                d.completedAt,
                d.total
        );
    }
}
