package com.amit.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.amit.rest.model.Product;

@RestController
public class ProductController {
    
    @GetMapping("/products")
    public List<Product> getProducts() {
        return List.of(
            new Product(1, "Laptop"),
            new Product(2, "Mobile"),
            new Product(3, "Tablet")
        );
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        // In a real application, you would fetch the product from a database or service
        // Here, we are returning a dummy product for demonstration purposes
        return new Product(id, "Mobile");
    }
}