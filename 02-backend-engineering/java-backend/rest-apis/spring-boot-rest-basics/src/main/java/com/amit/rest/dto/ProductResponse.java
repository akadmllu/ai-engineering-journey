package com.amit.rest.dto;

public class ProductResponse {
    private Integer id;
    private String name;
    private double price;

    public ProductResponse(Integer id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public ProductResponse() {}

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
