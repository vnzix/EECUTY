
package com.eecuty.marketplace.repository;

import com.eecuty.marketplace.model.Product;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryProductRepository implements Repository<Product> {
    private final Map<String, Product> store = new ConcurrentHashMap<>();

    @Override
    public Product save(Product entity) {
        store.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void deleteById(String id) {
        store.remove(id);
    }

    public List<Product> findByCategory(String categoryName) {
        return store.values().stream()
            .filter(p -> p.getCategoria() != null && p.getCategoria().name().equalsIgnoreCase(categoryName))
            .collect(Collectors.toList());
    }

    public List<Product> searchByName(String term) {
        String t = term == null ? "" : term.toLowerCase();
        return store.values().stream()
            .filter(p -> p.getNome() != null && (p.getNome().toLowerCase().contains(t) || (p.getDescricao() != null && p.getDescricao().toLowerCase().contains(t))))
            .collect(Collectors.toList());
    }
}
