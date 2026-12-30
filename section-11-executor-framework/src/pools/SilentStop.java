package pools;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SilentStop {
    public static void main(String[] args) throws InterruptedException {
        try (var pool = Executors.newSingleThreadScheduledExecutor()) {
            int[] count = {0};
            pool.scheduleAtFixedRate(() -> {
                try {
                    count[0]++;
                    if (count[0] == 3) throw new IllegalStateException();
                    System.out.println("Check " + count[0]);
                } catch (Exception e) {
                    System.out.println("Problem: " + e);
                }
            }, 0, 500, TimeUnit.MILLISECONDS);
            Thread.sleep(3000);
            System.out.println("Main is finished");
            pool.shutdown();
        }
    }
}
