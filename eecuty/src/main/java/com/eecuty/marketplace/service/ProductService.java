
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.Product;
import com.eecuty.marketplace.repository.InMemoryProductRepository;

import java.util.List;
import java.util.Optional;

public class ProductService {
    private final InMemoryProductRepository productRepository;

    public ProductService(InMemoryProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product addProduct(Product p) {
        return productRepository.save(p);
    }

    public List<Product> listAll() {
        return productRepository.findAll();
    }

    public Optional<Product> findById(String id) {
        return productRepository.findById(id);
    }

    public List<Product> findByCategory(String category) {
        if (category == null || category.isBlank()) return listAll();
        return productRepository.findByCategory(category);
    }

    public List<Product> search(String term) {
        return productRepository.searchByName(term);
    }
}
