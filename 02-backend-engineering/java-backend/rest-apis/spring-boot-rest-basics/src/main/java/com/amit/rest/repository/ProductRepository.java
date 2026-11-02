package com.amit.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.amit.rest.model.Product;

public interface ProductRepository extends 
    JpaRepository<Product, Integer>,
    JpaSpecificationExecutor<Product> {

}
