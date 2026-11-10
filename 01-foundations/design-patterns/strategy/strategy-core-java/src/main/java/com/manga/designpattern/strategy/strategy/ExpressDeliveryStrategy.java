package com.manga.designpattern.strategy.strategy;

import java.math.BigDecimal;

public class ExpressDeliveryStrategy implements DeliveryChargeStrategy {

    private static final BigDecimal BASE_CHARGE = BigDecimal.valueOf(30);
    private static final BigDecimal PER_MILE_CHARGE = BigDecimal.valueOf(15);

    @Override
    public BigDecimal calculateCharge(BigDecimal distance) {
        if (distance == null || distance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero");
        }
        // Express delivery charge is $15.00 per mile
        return BASE_CHARGE.add(distance.multiply(PER_MILE_CHARGE));
    }
    
}
 