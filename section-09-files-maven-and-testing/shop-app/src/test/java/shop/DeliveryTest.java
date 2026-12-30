package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryTest {
    @Test
    void freeFrom500() {
        assertEquals(0, Delivery.fee(500));
    }

    @Test
    void costs40Below500() {
        assertEquals(40, Delivery.fee(499));
        assertEquals(40, Delivery.fee(1));
    }
}
