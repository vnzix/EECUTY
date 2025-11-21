
package com.eecuty.marketplace.repository;

import com.eecuty.marketplace.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUserRepository implements Repository<User> {
    private final Map<String, User> store = new ConcurrentHashMap<>();

    @Override
    public User save(User entity) {
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<User> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }

    public Optional<User> findByUsername(String username) {
        return store.values().stream().filter(u -> u.getUsername() != null && u.getUsername().equalsIgnoreCase(username)).findFirst();
    }

    public Optional<User> findByEmail(String email) {
        return store.values().stream().filter(u -> u.getEmail() != null && u.getEmail().equalsIgnoreCase(email)).findFirst();
    }
}
