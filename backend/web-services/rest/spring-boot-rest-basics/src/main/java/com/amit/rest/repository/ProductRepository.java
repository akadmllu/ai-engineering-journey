package com.amit.rest.repository;

import java.util.List;
import java.util.ArrayList;

import com.amit.rest.model.Product;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {
    private final List<Product> products = new ArrayList<>(
        List.of(
            new Product(1, "Laptop", 75000.0),
            new Product(2, "Mobile", 50000.0),
            new Product(3, "Tablet", 30000.0)
        )
    );

    public List<Product> findAll() {
        return List.copyOf(products);
    }

    public Product findById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }

    public void save(Product product) {
        products.add(product);
    }

    public boolean deleteById(int id) {
        return products.removeIf(product -> product.getId() == id);
    }
}
