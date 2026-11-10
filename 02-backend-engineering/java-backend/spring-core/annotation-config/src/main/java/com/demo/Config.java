package com.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("com.demo")
@PropertySource("car.properties")
public class Config {
    @Bean 
    public Vehicle car() {
        Car car = new Car(getFestiveDiscount());
        return car;
    }

    @Bean
    public Discount getFestiveDiscount() {
        FestivalDiscount discount = new FestivalDiscount();
        return discount;
    }
}
