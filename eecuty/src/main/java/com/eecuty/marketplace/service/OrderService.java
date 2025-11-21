
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.Order;
import com.eecuty.marketplace.model.Cart;
import com.eecuty.marketplace.model.CartItem;
import com.eecuty.marketplace.repository.InMemoryOrderRepository;

import java.util.List;

public class OrderService {
    private final InMemoryOrderRepository orderRepo;

    public OrderService(InMemoryOrderRepository repo) {
        this.orderRepo = repo;
    }

    public Order createOrder(String userId, Cart cart) {
        List<CartItem> items = cart.getItems();
        if (items.isEmpty()) throw new IllegalArgumentException("Carrinho vazio");
        Order order = new Order(userId, items);
        orderRepo.save(order);
        cart.clear();
        return order;
    }
}
