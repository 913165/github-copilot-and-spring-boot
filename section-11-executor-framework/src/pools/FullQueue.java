package pools;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class FullQueue {
    public static void main(String[] args) {
        try (var pool = new ThreadPoolExecutor(1, 1, 0, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2),
                new ThreadPoolExecutor.CallerRunsPolicy())) {
            for (int i = 1; i <= 5; i++) {
                int task = i;
                pool.submit(() -> {
                    try {
                        Thread.sleep(1000);
                        System.out.println("Task " + task + " done by "
                                + Thread.currentThread().getName());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
        }
    }
}
