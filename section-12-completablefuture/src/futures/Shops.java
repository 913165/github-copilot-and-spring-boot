package futures;

import java.util.concurrent.CompletableFuture;

public class Shops {
    public static CompletableFuture<Offer> ask(String shop, int millis, int price) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            if (price == 0) {
                throw new IllegalStateException(shop + " is offline");
            }
            return new Offer(shop, price);
        });
    }
}
