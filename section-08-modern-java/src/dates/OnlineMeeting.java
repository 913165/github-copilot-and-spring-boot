package dates;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class OnlineMeeting {
    public static void main(String[] args) {
        ZonedDateTime meeting = ZonedDateTime.of(
                2027, 3, 10, 15, 30, 0, 0, ZoneId.of("Asia/Kolkata"));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "EEE HH:mm", Locale.ENGLISH);

        System.out.println(meeting.withZoneSameInstant(
                ZoneId.of("Europe/London")).format(formatter));
        System.out.println(meeting.withZoneSameInstant(
                ZoneId.of("America/New_York")).format(formatter));
    }
}
