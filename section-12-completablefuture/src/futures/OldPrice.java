package futures;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class OldPrice {
    public static void main(String[] args) {
        int price = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return 520;
        }).completeOnTimeout(500, 1, TimeUnit.SECONDS).join();
        System.out.println("Price: " + price);
    }
}
