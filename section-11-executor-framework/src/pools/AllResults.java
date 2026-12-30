package pools;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class AllResults {
    static Callable<Integer> price(int seconds, int amount) {
        return () -> {
            Thread.sleep(seconds * 1000L);
            return amount;
        };
    }

    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();
        try (var pool = Executors.newFixedThreadPool(3)) {
            var results = pool.invokeAll(List.of(
                    price(1, 4200), price(2, 3900), price(3, 5100)));
            int cheapest = Integer.MAX_VALUE;
            for (var result : results) {
                int value = result.get();
                System.out.println(value);
                cheapest = Math.min(cheapest, value);
            }
            System.out.println("Cheapest " + cheapest);
        }
        System.out.printf("%.3f seconds%n", (System.nanoTime() - start) / 1e9);
    }
}
