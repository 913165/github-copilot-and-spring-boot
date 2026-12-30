package futures;

import java.util.concurrent.CompletableFuture;

public class CoffeeChain {
    public static void main(String[] args) {
        CompletableFuture.supplyAsync(() -> "beans")
                .thenApply(beans -> "ground " + beans)
                .thenApply(ground -> "coffee from " + ground)
                .thenAccept(System.out::println)
                .thenRun(() -> System.out.println("Clean the kitchen"))
                .join();
    }
}
