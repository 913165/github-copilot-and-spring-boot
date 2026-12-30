package dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateText {
    public static void main(String[] args) {
        DateTimeFormatter input = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = LocalDate.parse("05/03/2027", input);

        System.out.println(date);
        System.out.println(date.format(
                DateTimeFormatter.ofPattern("d MMMM uuuu", Locale.ENGLISH)));
    }
}
