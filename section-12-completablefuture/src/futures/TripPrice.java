package futures;

import java.util.concurrent.CompletableFuture;

public class TripPrice {
    public static void main(String[] args) {
        long start = System.nanoTime();
        var flight = CompletableFuture.supplyAsync(() -> price(2000, 21000));
        var hotel = CompletableFuture.supplyAsync(() -> price(1000, 9000));
        int total = flight.thenCombine(hotel, Integer::sum).join();
        System.out.println("Total: " + total);
        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }

    private static int price(int millis, int amount) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        return amount;
    }
}
