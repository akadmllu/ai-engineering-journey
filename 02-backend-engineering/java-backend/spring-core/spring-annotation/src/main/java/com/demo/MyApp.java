package com.demo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MyApp {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("config.xml")) {
            Vehicle vehicle = context.getBean("car", Vehicle.class);
            System.out.println(vehicle.getMileage());
            System.out.println(vehicle.getDiscount());
            System.out.println(vehicle.getMaximumRetailPrice());
        }
    }
}
