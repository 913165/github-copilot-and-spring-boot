package com.cityshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalTime;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ShopHoursTest {
    @ParameterizedTest
    @CsvSource({
            "08:59, false",
            "09:00, true",
            "17:59, true",
            "18:00, false"
    })
    void checksHours(String time, boolean expected) {
        var status = ShopHours.status(
                LocalTime.parse(time),
                LocalTime.parse("09:00"),
                LocalTime.parse("18:00"));
        assertEquals(expected, status.open());
    }
}
