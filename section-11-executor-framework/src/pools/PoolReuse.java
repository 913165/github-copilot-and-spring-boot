package pools;

import java.util.concurrent.Executors;

public class PoolReuse {
    public static void main(String[] args) throws InterruptedException {
        try (var pool = Executors.newCachedThreadPool()) {
            for (int i = 0; i < 3; i++) {
                pool.submit(() -> System.out.println(
                        Thread.currentThread().getName()));
            }
            Thread.sleep(500);
            for (int i = 0; i < 3; i++) {
                pool.submit(() -> System.out.println(
                        Thread.currentThread().getName()));
            }
        }
    }
}
