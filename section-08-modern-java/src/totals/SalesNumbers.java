package totals;

import java.util.Comparator;
import java.util.List;

public class SalesNumbers {
    public static void main(String[] args) {
        List<Sale> sales = List.of(
                new Sale("Lamp", "Mumbai", 1200),
                new Sale("Chair", "Leeds", 3400),
                new Sale("Lamp", "Leeds", 1500),
                new Sale("Table", "Mumbai", 8000),
                new Sale("Chair", "Mumbai", 2900)
        );

        int total = sales.stream().mapToInt(Sale::amount).sum();
        double average = sales.stream().mapToInt(Sale::amount).average().orElseThrow();
        String biggest = sales.stream()
                .max(Comparator.comparingInt(Sale::amount))
                .orElseThrow()
                .product();

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Biggest sale: " + biggest);
    }
}
