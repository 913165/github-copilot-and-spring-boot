package com.citymail;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Show {

    private static final DateTimeFormatter TIME =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void line(String text) {
        System.out.printf("%s [%s] %s%n", LocalTime.now().format(TIME),
                Thread.currentThread().getName(), text);
    }
}
