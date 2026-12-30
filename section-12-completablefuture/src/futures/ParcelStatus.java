package futures;

import java.util.concurrent.CompletableFuture;

public class ParcelStatus {
    public static CompletableFuture<String> check(int number) {
        return CompletableFuture.supplyAsync(() -> {
            if (number < 1) {
                throw new IllegalArgumentException("Invalid parcel number");
            }
            return "On the way";
        }).handle((status, error) ->
                error == null ? status : "Error: " + error.getCause().getMessage());
    }

    public static void main(String[] args) {
        System.out.println(check(7).join());
        System.out.println(check(0).join());
    }
}
