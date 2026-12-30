package com.cityshop;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ShopHours {
    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("HH:mm");

    public static ShopStatus status(
            LocalTime now, LocalTime opens, LocalTime closes) {
        boolean open = !now.isBefore(opens) && now.isBefore(closes);
        String message = open
                ? "Open until " + closes.format(TIME)
                : "We open at " + opens.format(TIME);
        return new ShopStatus(open, message);
    }
}
