package report;

import java.time.YearMonth;
import java.util.List;

public class ReportApp {
    public static void main(String[] args) {
        List<Order> orders = OrderFile.load();

        System.out.println(MonthReport.create(orders, YearMonth.of(2027, 1)));
        System.out.println();
        System.out.println(MonthReport.create(orders, YearMonth.of(2027, 2)));
        System.out.println();
        System.out.println(MonthReport.create(orders, YearMonth.of(2027, 3)));
    }
}
