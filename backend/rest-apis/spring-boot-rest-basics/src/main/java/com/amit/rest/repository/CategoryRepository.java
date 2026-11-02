package com.amit.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amit.rest.model.Category;

public interface CategoryRepository
    extends JpaRepository<Category, Integer> {
    
}
