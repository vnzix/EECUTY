
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.Cart;
import com.eecuty.marketplace.model.CartItem;
import com.eecuty.marketplace.model.Product;
import com.eecuty.marketplace.repository.InMemoryProductRepository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CartService {
    private final Map<String, Cart> carts = new ConcurrentHashMap<>();
    private final InMemoryProductRepository productRepository;

    public CartService(InMemoryProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Cart getCartForUser(String userId) {
        return carts.computeIfAbsent(userId, k -> new Cart());
    }

    public void addToCart(String userId, String productId, int quantity) {
        Product p = productRepository.findById(productId).orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));
        Cart cart = getCartForUser(userId);
        cart.addItem(new CartItem(productId, quantity, p.getPreco()));
    }

    public void clearCart(String userId) {
        getCartForUser(userId).clear();
    }
}
