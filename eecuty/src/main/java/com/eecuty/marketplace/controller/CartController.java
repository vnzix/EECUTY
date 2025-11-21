
package com.eecuty.marketplace.controller;

import com.eecuty.marketplace.dto.AddToCartRequest;
import com.eecuty.marketplace.model.Cart;
import com.eecuty.marketplace.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/user/{userId}/add")
    public ResponseEntity<?> addToCart(@PathVariable String userId, @RequestBody AddToCartRequest req) {
        cartService.addToCart(userId, req.getProductId(), req.getQuantity());
        return ResponseEntity.ok(java.util.Map.of("status", "added"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getCart(@PathVariable String userId) {
        Cart cart = cartService.getCartForUser(userId);
        return ResponseEntity.ok(cart);
    }
}
