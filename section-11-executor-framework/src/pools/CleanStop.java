package pools;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CleanStop {
    public static void main(String[] args) throws InterruptedException {
        try (var pool = Executors.newFixedThreadPool(1)) {
            for (int i = 1; i <= 4; i++) {
                int job = i;
                pool.submit(() -> {
                    try {
                        Thread.sleep(1000);
                        System.out.println("Job " + job + " done");
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                });
            }
            pool.shutdown();
            if (!pool.awaitTermination(2500, TimeUnit.MILLISECONDS)) {
                int neverStarted = pool.shutdownNow().size();
                System.out.println("Jobs never started: " + neverStarted);
            }
        }
    }
}
