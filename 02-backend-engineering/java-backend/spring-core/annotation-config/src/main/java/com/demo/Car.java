package com.demo;

import org.springframework.beans.factory.annotation.Value;

public class Car implements Vehicle{

    private Discount discount;

    @Value("${car.mrp}")
    private int mrp;

    public Car(Discount discount) {
        this.discount = discount;
    }

    @Override
    public String getMileage() {
        return "Mileage of Car is 15 km/l";
    }
    
    public String getDiscount() {
        return discount.getDiscount();
    }

    public int getMrp() {
        return mrp;
    }
}
