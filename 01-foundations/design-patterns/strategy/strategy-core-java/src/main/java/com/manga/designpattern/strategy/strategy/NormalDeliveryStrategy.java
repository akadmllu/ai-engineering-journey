package com.manga.designpattern.strategy.strategy;

import java.math.BigDecimal;

public class NormalDeliveryStrategy implements DeliveryChargeStrategy {

    private static final BigDecimal BASE_CHARGE = BigDecimal.valueOf(30);

    @Override
    public BigDecimal calculateCharge(BigDecimal distance) {
        // Normal delivery charge is a flat rate of $30.00
        return BASE_CHARGE;
    }
    
}
