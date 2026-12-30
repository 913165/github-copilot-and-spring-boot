package pools;

import java.util.concurrent.Executors;

public class OrderKitchen {
    public static void main(String[] args) {
        long start = System.nanoTime();
        try (var pool = Executors.newFixedThreadPool(3)) {
            for (int i = 1; i <= 6; i++) {
                int order = i;
                pool.submit(() -> {
                    try {
                        Thread.sleep(1000);
                        System.out.println("Order " + order + " cooked by "
                                + Thread.currentThread().getName());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
        System.out.printf("%.3f seconds%n", (System.nanoTime() - start) / 1e9);
    }
}
