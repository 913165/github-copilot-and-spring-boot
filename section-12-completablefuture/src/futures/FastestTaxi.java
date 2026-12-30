package futures;

import java.util.concurrent.CompletableFuture;

public class FastestTaxi {
    public static void main(String[] args) {
        var city = taxi("City Cab", 900);
        var blue = taxi("Blue Taxi", 400);
        var quick = taxi("Quick Ride", 700);
        System.out.println("First: "
                + CompletableFuture.anyOf(city, blue, quick).join());
    }

    private static CompletableFuture<String> taxi(String name, int millis) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return name;
        });
    }
}
