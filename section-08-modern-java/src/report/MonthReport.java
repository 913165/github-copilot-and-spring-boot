package report;

import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MonthReport {
    public static String create(List<Order> orders, YearMonth month) {
        List<Order> monthlyOrders = orders.stream()
                .filter(order -> YearMonth.from(order.date()).equals(month))
                .toList();

        if (monthlyOrders.isEmpty()) {
            return "No orders in " + month;
        }

        long total = monthlyOrders.stream()
                .mapToLong(Order::amount)
                .sum();

        return """
                Month: %s
                Orders: %d
                Total: Rs %d
                Best city: %s
                Products:
                %s
                """.formatted(
                month,
                monthlyOrders.size(),
                total,
                bestCity(monthlyOrders),
                products(monthlyOrders)).stripTrailing();
    }

    private static String bestCity(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::city,
                        Collectors.summingLong(Order::amount)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .findFirst()
                .orElseThrow()
                .getKey();
    }

    private static String products(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        Order::product,
                        Collectors.summingLong(Order::amount)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .map(entry -> "- " + entry.getKey() + ": Rs " + entry.getValue())
                .collect(Collectors.joining("\n"));
    }
}
