
package com.eecuty.marketplace.config;

import com.eecuty.marketplace.repository.InMemoryOrderRepository;
import com.eecuty.marketplace.repository.InMemoryProductRepository;
import com.eecuty.marketplace.repository.InMemoryUserRepository;
import com.eecuty.marketplace.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public InMemoryProductRepository productRepository() {
        return new InMemoryProductRepository();
    }

    @Bean
    public InMemoryUserRepository userRepository() {
        return new InMemoryUserRepository();
    }

    @Bean
    public InMemoryOrderRepository orderRepository() {
        return new InMemoryOrderRepository();
    }

    @Bean
    public ProductService productService(InMemoryProductRepository repo) {
        return new ProductService(repo);
    }

    @Bean
    public UserService userService(InMemoryUserRepository repo) {
        return new UserService(repo);
    }

    @Bean
    public AuthService authService(UserService userService) {
        return new AuthService(userService);
    }

    @Bean
    public CartService cartService(InMemoryProductRepository repo) {
        return new CartService(repo);
    }

    @Bean
    public OrderService orderService(InMemoryOrderRepository repo) {
        return new OrderService(repo);
    }
}
