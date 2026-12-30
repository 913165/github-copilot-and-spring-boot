package shop;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "1, 100",
            "9, 900",
            "10, 900",
            "11, 990"
    })
    void calculatesTotal(int quantity, int expected) {
        assertEquals(expected, PriceCalculator.total(100, quantity));
    }

    @Test
    void rejectsZeroQuantity() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> PriceCalculator.total(100, 0)
        );
        assertEquals("Quantity must be at least 1", exception.getMessage());
    }
}
