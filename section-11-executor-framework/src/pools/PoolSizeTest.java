package pools;

import java.util.concurrent.Executors;

public class PoolSizeTest {
    static void test(int size) {
        long start = System.nanoTime();
        try (var pool = Executors.newFixedThreadPool(size)) {
            for (int i = 0; i < 20; i++) {
                pool.submit(() -> {
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
        long millis = (System.nanoTime() - start) / 1_000_000;
        System.out.println(size + " threads: " + millis + " ms");
    }

    public static void main(String[] args) {
        test(1);
        test(5);
        test(20);
    }
}
