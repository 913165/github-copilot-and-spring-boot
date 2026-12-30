package futures;

import java.util.concurrent.CompletableFuture;

public class PizzaOrder {
    public static void main(String[] args) throws InterruptedException {
        var order = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return "Margherita";
        }).thenAccept(pizza -> System.out.println("Ding! Your " + pizza + " is ready."));

        for (int i = 0; i < 3; i++) {
            System.out.println("Reading a book");
            Thread.sleep(500);
        }
        order.join();
    }
}
