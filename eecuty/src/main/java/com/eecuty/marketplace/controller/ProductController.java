
package com.eecuty.marketplace.controller;

import com.eecuty.marketplace.model.Product;
import com.eecuty.marketplace.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> listAll(@RequestParam(required = false) String category, @RequestParam(required = false) String q) {
        if (q != null && !q.isBlank()) return productService.search(q);
        if (category != null && !category.isBlank()) return productService.findByCategory(category);
        return productService.listAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable String id) {
        return productService.findById(id).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }
}
