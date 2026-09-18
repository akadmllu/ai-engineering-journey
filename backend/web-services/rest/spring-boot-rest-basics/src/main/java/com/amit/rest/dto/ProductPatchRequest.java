package com.amit.rest.dto;

import jakarta.validation.constraints.Positive;

public class ProductPatchRequest {
    private String name;

    @Positive(message = "Price must be greater than zero")
    private Double price;

    public ProductPatchRequest(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    public ProductPatchRequest() {}

    public String getName() {
        return name;
    }

    public Double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
