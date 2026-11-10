package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Car implements Vehicle {

    //Field Injection
    @Autowired
    @Qualifier("festivalDiscount")
    Discount discount;

    @Value("${car.mrp}")
    private double maximumRetailPrice;

    //Constructor Injection
    // @Autowired 
    // public Car(Discount discount) {
    //     this.discount = discount;
    // }

    public double getMaximumRetailPrice() {
        return maximumRetailPrice;
    }

    @Override
    public String getMileage() {
        return "Mileage of Car is 15 km/l";
    }

    public String getDiscount() {
        return discount.getDiscount();
    }
    
    //Setter Injection
    // @Autowired
    // public void setDiscount(Discount discount) {
    //     this.discount = discount;
    // }
}
