package com.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MyApp {
    public static void main(String[] args) {
        try(AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class)) {
            Vehicle vehicle = context.getBean("car", Vehicle.class);
            System.out.println(vehicle.getMileage());
            System.out.println(vehicle.getDiscount());
            System.out.println(vehicle.getMrp());
        }
    }
}