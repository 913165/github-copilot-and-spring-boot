package com.cityshop;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalTime;
import java.time.ZoneId;
import org.junit.jupiter.api.Test;

public class HoursControllerTest {
    @Test
    public void openBeforeClosing() {
        assertTrue(controller("2026-01-01T12:29:00Z").status().open());
    }

    @Test
    public void closedAtClosing() {
        assertFalse(controller("2026-01-01T12:30:00Z").status().open());
    }

    private HoursController controller(String instant) {
        Clock clock = Clock.fixed(
                Instant.parse(instant), ZoneId.of("Asia/Kolkata"));
        return new HoursController(
                clock, LocalTime.of(9, 0), LocalTime.of(18, 0));
    }
}
