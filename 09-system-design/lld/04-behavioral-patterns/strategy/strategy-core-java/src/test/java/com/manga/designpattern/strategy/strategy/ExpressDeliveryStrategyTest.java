package com.manga.designpattern.strategy.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

public class ExpressDeliveryStrategyTest {

    @Test
    void shouldCalulateExpressDeliveryCharge() {
        
        ExpressDeliveryStrategy strategy = new ExpressDeliveryStrategy();

        BigDecimal actual = strategy.calculateCharge(BigDecimal.valueOf(5));

        BigDecimal expected = BigDecimal.valueOf(105);

        assertEquals(0, expected.compareTo(actual));
        
    }

    @Test
    void shouldCalulateChargeForFractionalDistance() {
        
        ExpressDeliveryStrategy strategy = new ExpressDeliveryStrategy();

        BigDecimal actual = strategy.calculateCharge(BigDecimal.valueOf(0.5));

        BigDecimal expected = BigDecimal.valueOf(37.5);

        assertEquals(0, expected.compareTo(actual));
    }

    @Test
    void shouldThrowExceptionForZeroDistance() {
        
        ExpressDeliveryStrategy strategy = new ExpressDeliveryStrategy();

        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> strategy.calculateCharge(BigDecimal.ZERO)
        );

        assertEquals("Distance must be greater than zero", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNegativeDistance() {
        
        ExpressDeliveryStrategy strategy = new ExpressDeliveryStrategy();

        assertThrows(
            IllegalArgumentException.class, 
            () -> strategy.calculateCharge(BigDecimal.valueOf(-5))
        );
    }

    @Test
    void shouldThrowExceptionForNullDistance() {
        
        ExpressDeliveryStrategy strategy = new ExpressDeliveryStrategy();

        assertThrows(
            IllegalArgumentException.class, 
            () -> strategy.calculateCharge(null)
        );
    }
}
 