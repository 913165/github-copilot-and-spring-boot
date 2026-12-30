package futures;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class SlowBank {
    public static void main(String[] args) {
        long start = System.nanoTime();
        int balance = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return 1200;
        }).orTimeout(1, TimeUnit.SECONDS).exceptionally(error -> {
            System.out.println(error.getClass().getSimpleName());
            return -1;
        }).join();
        System.out.println("Balance: " + balance);
        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }
}
