
package com.eecuty.marketplace.service;

import com.eecuty.marketplace.model.*;
import com.eecuty.marketplace.repository.InMemoryProductRepository;
import com.eecuty.marketplace.repository.InMemoryUserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    private final InMemoryProductRepository productRepository;
    private final InMemoryUserRepository userRepository;

    public DataLoader(InMemoryProductRepository productRepository, InMemoryUserRepository userRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void load() {
        User demo = new User("Usuário Demo", "user@demo.com", "user", "1234");
        userRepository.save(demo);

        Product p1 = new Product("Talheres de Madeira", "Conjunto de talheres sustentáveis feitos de madeira de reflorestamento", 25.50, Category.TALHERES, "/assets/img/img1.jpg", "Ecológico", demo.getId());
        Product p2 = new Product("Pratos Compostáveis", "Pratos biodegradáveis feitos de fibras naturais", 45.00, Category.PRATOS, "/assets/img/img2.jpg", "Compostável", demo.getId());
        Product p3 = new Product("Kit Utensílios Sustentáveis", "Conjunto completo de utensílios ecológicos para o dia a dia", 32.90, Category.UTENSILIOS, "/assets/img/img3.webp", "Sustentável", demo.getId());

        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);
    }
}
