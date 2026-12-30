package totals;

import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class SalesGroups {
    public static void main(String[] args) {
        List<Sale> sales = List.of(
                new Sale("Lamp", "Mumbai", 1200),
                new Sale("Chair", "Leeds", 3400),
                new Sale("Lamp", "Leeds", 1500),
                new Sale("Table", "Mumbai", 8000),
                new Sale("Chair", "Mumbai", 2900)
        );

        var totalsByCity = sales.stream().collect(
                Collectors.groupingBy(
                        Sale::city,
                        TreeMap::new,
                        Collectors.summingInt(Sale::amount)
                )
        );

        var countsByProduct = sales.stream().collect(
                Collectors.groupingBy(
                        Sale::product,
                        TreeMap::new,
                        Collectors.counting()
                )
        );

        var productsByAmount = sales.stream().collect(
                Collectors.partitioningBy(
                        sale -> sale.amount() >= 3000,
                        Collectors.mapping(Sale::product, Collectors.toList())
                )
        );

        System.out.println("Totals by city: " + totalsByCity);
        System.out.println("Counts by product: " + countsByProduct);
        System.out.println("3000 and up: " + productsByAmount.get(true));
        System.out.println("Below 3000: " + productsByAmount.get(false));
    }
}
