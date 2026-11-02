package com.amit.rest.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amit.rest.model.Category;
import com.amit.rest.model.Product;
import com.amit.rest.repository.CategoryRepository;
import com.amit.rest.repository.ProductRepository;

@Configuration 
public class DataSeeder {
    @Bean
    CommandLineRunner loadDefaultProducts(ProductRepository productRepository, CategoryRepository categoryRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                Category electronics = categoryRepository.save(new Category("Electronics"));
                Category furniture = categoryRepository.save(new Category("Furniture"));

                Product keyboard = new Product("Keyboard", 3000);
                keyboard.setCategory(electronics);
                productRepository.save(keyboard);

                Product monitor = new Product("Monitor", 35000);
                monitor.setCategory(electronics);
                productRepository.save(monitor);
                
                Product lcd = new Product("LCD", 25000);
                lcd.setCategory(electronics);
                productRepository.save(lcd);
                
                Product mouse = new Product("Chair", 5000);
                mouse.setCategory(furniture);
                productRepository.save(mouse);
               
                Product laptop = new Product("Laptop", 75000);
                laptop.setCategory(electronics);
                productRepository.save(laptop);

                Product table = new Product("Table", 10000);
                table.setCategory(furniture);
                productRepository.save(table);
            }
        };
    }
    
}
