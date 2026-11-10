package com.manga.designpattern.strategy.strategy;

import java.math.BigDecimal;

/**
 * ScheduleDeliveryStrategy
 */
public class ScheduledDeliveryStrategy implements DeliveryChargeStrategy {

    private static final BigDecimal BASE_CHARGE = BigDecimal.valueOf(20);
    private static final BigDecimal PER_MILE_CHARGE = BigDecimal.valueOf(5);

    @Override
    public BigDecimal calculateCharge(BigDecimal distance) {
        // Schedule delivery charge is a flat rate of $20.00
        return BASE_CHARGE.add(distance.multiply(PER_MILE_CHARGE));
    }

    
}