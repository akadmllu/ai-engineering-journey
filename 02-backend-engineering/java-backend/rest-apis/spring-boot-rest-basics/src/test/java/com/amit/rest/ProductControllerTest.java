package com.amit.rest;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.amit.rest.model.Product;
import com.amit.rest.repository.ProductRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Autowired 
    private ProductRepository productRepository;

    private Product savedProduct;

    @BeforeEach 
    void setup() {
        productRepository.deleteAll();
        savedProduct = productRepository.save(new Product("Laptop", 75000));
    }
    
    @Test
    void shouldGetAllProducts() throws Exception {
        mockMvc.perform(get("/products"))
                .andExpect(status().isOk());
    }

    @Test
    void shouldGetProductByID() throws Exception {
        mockMvc.perform(get("/products/" + savedProduct.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void shouldCreateProduct() throws Exception {
        String requestBody = """
                {
                    "name": "Keyboard",
                    "price": 2500
                }
                """;

        mockMvc.perform(post("/products")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Keyboard"))
                .andExpect(jsonPath("$.price").value(2500.0));
    }

    @Test 
    void shouldUpdateProduct() throws Exception {
        String requestBody = """
                {
                    "name": "Gaming Laptop",
                    "price": 85000
                }
                """;

        mockMvc.perform(put("/products/" + savedProduct.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedProduct.getId()))
                .andExpect(jsonPath("$.name").value("Gaming Laptop"))
                .andExpect(jsonPath("$.price").value(85000.0));
    }

    @Test 
    void shouldPatchProduct() throws Exception {
        String requestBody = """
                {
                    "price": 90000
                }
                """;

        mockMvc.perform(patch("/products/" + savedProduct.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedProduct.getId()))
                .andExpect(jsonPath("$.name").value("Laptop"))
                .andExpect(jsonPath("$.price").value(90000.0));
    }

    @Test 
    void shouldDeleteProduct() throws Exception {
        mockMvc.perform(delete("/products/" + savedProduct.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    void shouldReturnNotFoundWhenProductDoesNotExist() throws Exception {
        mockMvc.perform(get("/products/999"))
                .andExpect(status().isNotFound());
    }

    @Test 
    void shouldRejectProductWithBlankName() throws Exception {
        String requestBody = """
                {
                    "name": "",
                    "price": 2500
                }
                """;

        mockMvc.perform(post("/products")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test 
    void shouldRejectProductWithNegativePrice() throws Exception {
        String requestBody = """
                {
                    "name": "Mouse",
                    "price": -500
                }
                """;

        mockMvc.perform(post("/products")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldFilterProductByNameAndPrice() throws Exception {
        mockMvc.perform(get("/products")
                    .param("name", "lap")
                    .param("minPrice", "5000")
                    .param("maxPrice", "80000")
                    .param("page", "0")
                    .param("size", "2")
                    .param("sort", "price,desc"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.content[0].name").value("Laptop"))
                .andExpect(jsonPath("$.content[0].price").value(75000));
    }

    @Test
    void shouldReturnBadRequestForInvalidPriceRange() throws Exception {
        mockMvc.perform(get("/products")
                    .param("minPrice", "50000")
                    .param("maxPrice", "10000"))
                .andExpect(status().isBadRequest());
    }
}
