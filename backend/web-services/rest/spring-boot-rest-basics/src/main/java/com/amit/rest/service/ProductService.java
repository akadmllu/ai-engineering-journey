package com.amit.rest.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.amit.rest.dto.ProductPatchRequest;
import com.amit.rest.dto.ProductRequest;
import com.amit.rest.dto.ProductResponse;
import com.amit.rest.exception.ProductNotFoundException;
import com.amit.rest.model.Product;
import com.amit.rest.repository.ProductRepository;

@Service
public class ProductService {
    private int nextId = 4;

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getProductResponse() {
        return productRepository.findAll().stream().map(this::toResponse).toList();
    }

    private Product getProductById(int id) {
        Product product = productRepository.findById(id);
        if(product == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        return product;
    }

    public ProductResponse getProductResponseById(int id) {
        Product product = getProductById(id);
        return toResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product newProduct = new Product(nextId++, request.getName(), request.getPrice());
        productRepository.save(newProduct);
        return toResponse(newProduct);
    }

    public ProductResponse updateProduct(int id, ProductRequest request) {
        Product existingProduct = productRepository.findById(id);
        if(existingProduct == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        existingProduct.setName(request.getName());
        existingProduct.setPrice(request.getPrice());
        return toResponse(existingProduct);
    }

    public ProductResponse patchProduct(int id, ProductPatchRequest request) {
        Product existingProduct = productRepository.findById(id);

        if(existingProduct == null) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        if(request.getName() != null) {
            if(request.getName().isBlank()) {
                throw new IllegalArgumentException("Product name cannot be blank");
            }
            existingProduct.setName(request.getName());
        }
        if(request.getPrice() != null) {
            existingProduct.setPrice(request.getPrice());
        }

        return toResponse(existingProduct);
    }

    public boolean deleteProduct(int id) {
        boolean deleted = productRepository.deleteById(id);

        if(!deleted) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }
        return deleted;
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }
}