
package com.eecuty.marketplace.repository;

import com.eecuty.marketplace.model.Order;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderRepository implements Repository<Order> {
    private final Map<String, Order> store = new ConcurrentHashMap<>();

    @Override
    public Order save(Order entity) {
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Order> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Order> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }

    public List<Order> findByUserId(String userId) {
        List<Order> out = new ArrayList<>();
        for (Order o : store.values()) {
            if (o.getUserId().equals(userId)) out.add(o);
        }
        return out;
    }
}
