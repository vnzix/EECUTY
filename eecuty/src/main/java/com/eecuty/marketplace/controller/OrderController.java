
package com.eecuty.marketplace.controller;

import com.eecuty.marketplace.model.Order;
import com.eecuty.marketplace.model.Cart;
import com.eecuty.marketplace.service.CartService;
import com.eecuty.marketplace.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/user/{userId}/create")
    public ResponseEntity<?> createOrder(@PathVariable String userId) {
        Cart cart = cartService.getCartForUser(userId);
        Order order = orderService.createOrder(userId, cart);
        return ResponseEntity.ok(order);
    }
}
