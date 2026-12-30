package com.manga.designpattern.strategy.strategy;

import java.math.BigDecimal;

public class PremiumDeliveryStrategy implements DeliveryChargeStrategy {
    @Override
    public BigDecimal calculateCharge(BigDecimal orderAmount) {
        // Premium delivery charge is 0
        return BigDecimal.ZERO;
    }
    
}
