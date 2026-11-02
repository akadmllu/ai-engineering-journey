package com.amit.rest.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.amit.rest.dto.ProductPatchRequest;
import com.amit.rest.dto.ProductRequest;
import com.amit.rest.dto.ProductResponse;
import com.amit.rest.exception.ProductNotFoundException;
import com.amit.rest.model.Product;
import com.amit.rest.repository.ProductRepository;
import com.amit.rest.response.PageResponse;
import com.amit.rest.specification.ProductSpecification;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public PageResponse<ProductResponse> filterProduct(String name, Double minPrice, Double maxPrice, Integer category, Pageable pageable) {
        Specification<Product> specification = null;

        if(name != null && !name.isBlank()) {
            specification = specification == null ? Specification.where(ProductSpecification.nameContains(name)) : specification.and(ProductSpecification.nameContains(name));
        }

        if(minPrice != null) {
            specification = specification == null ? Specification.where(ProductSpecification.priceGreaterThanOrEqualTo(minPrice)) : specification.and(ProductSpecification.priceGreaterThanOrEqualTo(minPrice));
        }

        if(maxPrice != null) {
            specification = specification == null ? Specification.where(ProductSpecification.priceLessThanOrEqualTo(maxPrice)) : specification.and(ProductSpecification.priceLessThanOrEqualTo(maxPrice));
        }

        if(category != null) {
            specification = specification == null ? Specification.where(ProductSpecification.categoryEquals(category)) : specification.and(ProductSpecification.categoryEquals(category));
        }

        Page<ProductResponse> productPage = productRepository.findAll(specification, pageable).map(this::toResponse);
        
        return toPageResponse(productPage);
    }

    private Product getProductById(int id) {
        Optional<Product> product = productRepository.findById(id);
        if(product.isEmpty()) {
            throw new ProductNotFoundException("Product with id " + id + " not found");
        }

        return product.get();
    }

    public ProductResponse getProductResponseById(int id) {
        Product product = getProductById(id);

        return toResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {
        Product newProduct = new Product(request.getName(), request.getPrice());
        Product savedProduct = productRepository.save(newProduct);

        return toResponse(savedProduct);
    }

    public ProductResponse updateProduct(int id, ProductRequest request) {
        Product existingProduct = getProductById(id);

        existingProduct.setName(request.getName());
        existingProduct.setPrice(request.getPrice());

        return toResponse(existingProduct);
    }

    public ProductResponse patchProduct(int id, ProductPatchRequest request) {
        Product existingProduct = getProductById(id);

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

    public void  deleteProduct(int id) {
        Product existingProduct = getProductById(id);
        productRepository.delete(existingProduct);
    }

    private ProductResponse toResponse(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
    }

    private PageResponse<ProductResponse> toPageResponse(Page<ProductResponse> productPage) {
        return new PageResponse<>(
            productPage.getContent(),
            productPage.getNumber(),
            productPage.getSize(),
            productPage.getTotalElements(),
            productPage.getTotalPages(),
            productPage.isFirst(),
            productPage.isLast()
        );
    }
}