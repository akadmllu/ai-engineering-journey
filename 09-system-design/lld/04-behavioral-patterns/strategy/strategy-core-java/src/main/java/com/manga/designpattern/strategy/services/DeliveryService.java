package com.manga.designpattern.strategy.services;

import java.math.BigDecimal;

import com.manga.designpattern.strategy.factory.DeliveryStrategyFactory;
import com.manga.designpattern.strategy.strategy.DeliveryChargeStrategy;

public class DeliveryService {
    private final DeliveryStrategyFactory strategyFactory;

    public DeliveryService(DeliveryStrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
    }

    public BigDecimal calculateCharge(String deliveryType, BigDecimal distance) {
        DeliveryChargeStrategy strategy = strategyFactory.getStrategy(deliveryType);
        return strategy.calculateCharge(distance);
    }
}
