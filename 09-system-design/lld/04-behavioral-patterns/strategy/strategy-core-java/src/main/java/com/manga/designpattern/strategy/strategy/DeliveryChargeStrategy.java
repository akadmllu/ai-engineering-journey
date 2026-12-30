package com.manga.designpattern.strategy.strategy;

import java.math.BigDecimal;

public interface DeliveryChargeStrategy {
    BigDecimal calculateCharge(BigDecimal distance);
}
