package com.amit.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ProductRequest {
    @NotBlank(message = "Name cannot be blank")
    private String name;

    @Positive(message = "Price must be greater than zero")
    private double price;

    public ProductRequest(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public ProductRequest() {}

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
