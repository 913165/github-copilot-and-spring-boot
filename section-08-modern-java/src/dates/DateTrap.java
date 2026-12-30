package dates;

import java.time.LocalDate;

public class DateTrap {
    public static void main(String[] args) {
        LocalDate invoice = LocalDate.of(2027, 1, 31);
        invoice.plusDays(30);
        System.out.println(invoice);
        System.out.println(invoice.plusMonths(1));
    }
}
