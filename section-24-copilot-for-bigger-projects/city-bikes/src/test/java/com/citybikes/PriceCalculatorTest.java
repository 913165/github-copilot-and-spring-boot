package com.citybikes;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PriceCalculatorTest {
    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    void chargesForStartedHours() {
        assertAll(
            () -> assertEquals(10, calculator.price(10, 1)),
            () -> assertEquals(10, calculator.price(10, 59)),
            () -> assertEquals(20, calculator.price(10, 61)),
            () -> assertEquals(50, calculator.price(10, 299))
        );
    }

    @Test
    void chargesExactHourBoundaries() {
        assertAll(
            () -> assertEquals(10, calculator.price(10, 60)),
            () -> assertEquals(20, calculator.price(10, 120)),
            () -> assertEquals(30, calculator.price(10, 180)),
            () -> assertEquals(40, calculator.price(10, 240)),
            () -> assertEquals(50, calculator.price(10, 300))
        );
    }

    @Test
    void capsPriceFromSixthHourOn() {
        assertAll(
            () -> assertEquals(50, calculator.price(10, 301)),
            () -> assertEquals(50, calculator.price(10, 359)),
            () -> assertEquals(50, calculator.price(10, 360)),
            () -> assertEquals(50, calculator.price(10, 1440))
        );
    }
}
