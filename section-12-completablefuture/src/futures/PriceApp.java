package futures;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class PriceApp {
    private static CompletableFuture<Optional<Offer>> get(
            String shop, int millis, int price) {
        return Shops.ask(shop, millis, price).orTimeout(2, TimeUnit.SECONDS)
                .handle((offer, error) -> {
                    if (error != null) {
                        Throwable cause = error.getCause() == null
                                ? error : error.getCause();
                        System.out.println(shop + ": " + cause);
                        return Optional.empty();
                    }
                    return Optional.of(offer);
                });
    }

    public static void main(String[] args) {
        long start = System.nanoTime();
        var requests = List.of(
                get("Toy World", 400, 899), get("Kids Corner", 900, 749),
                get("Play House", 200, 0), get("Fun Store", 6000, 699));
        CompletableFuture.allOf(requests.toArray(new CompletableFuture<?>[0])).join();
        var offers = requests.stream().map(CompletableFuture::join)
                .flatMap(Optional::stream)
                .sorted(Comparator.comparingInt(Offer::price)).toList();
        offers.forEach(System.out::println);
        System.out.println("Best: "
                + (offers.isEmpty() ? "No offers" : offers.getFirst()));
        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }
}
