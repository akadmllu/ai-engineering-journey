package com.manga.designpattern.strategy.factory;

import com.manga.designpattern.strategy.strategy.DeliveryChargeStrategy;
import com.manga.designpattern.strategy.strategy.ExpressDeliveryStrategy;
import com.manga.designpattern.strategy.strategy.NormalDeliveryStrategy;
import com.manga.designpattern.strategy.strategy.PremiumDeliveryStrategy;
import com.manga.designpattern.strategy.strategy.ScheduledDeliveryStrategy;

public class DeliveryStrategyFactory {
    public DeliveryChargeStrategy getStrategy(String deliveryType) {

        if(deliveryType == null) {
            throw new IllegalArgumentException("Delivery type cannot be null");
        }

        return switch (deliveryType.toLowerCase()) {
            case "normal" -> new NormalDeliveryStrategy();
            case "express" -> new ExpressDeliveryStrategy();
            case "premium" -> new PremiumDeliveryStrategy();
            case "schedule" -> new ScheduledDeliveryStrategy();

            default -> throw new IllegalArgumentException("Unsupported delivery type: " + deliveryType);
        };
    }
}
