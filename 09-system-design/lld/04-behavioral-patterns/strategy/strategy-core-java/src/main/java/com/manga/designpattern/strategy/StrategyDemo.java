package com.manga.designpattern.strategy;

import java.math.BigDecimal;

import com.manga.designpattern.strategy.factory.DeliveryStrategyFactory;
import com.manga.designpattern.strategy.services.DeliveryService;

public class StrategyDemo {
    public static void main(String[] args) {
        DeliveryStrategyFactory strategyFactory = new DeliveryStrategyFactory();
        DeliveryService deliveryService = new DeliveryService(strategyFactory);

        // Test Normal Delivery
        BigDecimal normalCharge = deliveryService.calculateCharge("normal", BigDecimal.valueOf(5));
        System.out.println("Normal Delivery Charge: $" + normalCharge);

        // Test Express Delivery
        BigDecimal expressCharge = deliveryService.calculateCharge("express", BigDecimal.valueOf(5));
        System.out.println("Express Delivery Charge: $" + expressCharge);

        // Test Premium Delivery
        BigDecimal premiumCharge = deliveryService.calculateCharge("premium", BigDecimal.valueOf(5));
        System.out.println("Premium Delivery Charge: $" + premiumCharge);

        // Test Scheduled Delivery
        BigDecimal scheduledCharge = deliveryService.calculateCharge("schedule", BigDecimal.valueOf(5));
        System.out.println("Scheduled Delivery Charge: $" + scheduledCharge);
    }
}
