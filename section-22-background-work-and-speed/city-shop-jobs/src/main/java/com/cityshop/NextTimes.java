package com.cityshop;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.scheduling.support.CronExpression;

public class NextTimes {

    public static void main(String[] args) {
        CronExpression cron = CronExpression.parse("0 0 7 * * MON-FRI");
        ZonedDateTime time = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        for (int i = 0; i < 5; i++) {
            time = cron.next(time);
            System.out.println(time.format(
                    DateTimeFormatter.ofPattern("EEEE, d MMMM, HH:mm")));
        }
    }
}
