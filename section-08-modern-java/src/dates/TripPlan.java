package dates;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class TripPlan {
    public static void main(String[] args) {
        LocalDate start = LocalDate.of(2026, 12, 28);
        int days = 6;
        LocalDate lastDay = start.plusDays(days - 1);

        System.out.println("Start: " + start);
        System.out.println("Last day: " + lastDay);
        System.out.println("Start weekday: " + start.getDayOfWeek());
        System.out.println("Days between: "
                + ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 1), start));
    }
}
