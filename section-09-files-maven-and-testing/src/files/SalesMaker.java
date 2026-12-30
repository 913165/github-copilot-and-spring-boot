package files;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Random;

public class SalesMaker {
    public static void main(String[] args) throws Exception {
        Random random = new Random(7);
        String[] cities = {"Mumbai", "Leeds", "Pune", "London"};
        String[] products = {"Lamp", "Chair", "Table", "Desk"};

        try (var writer = Files.newBufferedWriter(Path.of("sales.csv"))) {
            for (int i = 0; i < 100000; i++) {
                var day = LocalDate.of(2027, 1, random.nextInt(31) + 1);
                var city = cities[random.nextInt(cities.length)];
                var product = products[random.nextInt(products.length)];
                int price = random.nextInt(5000) + 1;
                writer.write(day + ";" + city + ";" + product + ";" + price);
                writer.newLine();
            }
        }
    }
}
