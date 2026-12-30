package futures;

import java.util.concurrent.CompletableFuture;

public class LoyaltyPoints {
    public static CompletableFuture<Integer> findCustomer(String email) {
        return CompletableFuture.supplyAsync(() -> {
            pause();
            return 42;
        });
    }

    public static CompletableFuture<Integer> loadPoints(int number) {
        return CompletableFuture.supplyAsync(() -> {
            pause();
            return 340;
        });
    }

    private static void pause() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        findCustomer("customer@example.com")
                .thenCompose(LoyaltyPoints::loadPoints)
                .thenAccept(points -> System.out.println("Points: " + points))
                .join();
    }
}
