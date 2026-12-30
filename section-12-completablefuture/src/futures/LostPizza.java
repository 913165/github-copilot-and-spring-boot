package futures;

import java.util.concurrent.CompletableFuture;

public class LostPizza {
    public static void main(String[] args) {
        CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
            return "Margherita";
        }).thenAccept(pizza -> System.out.println("Ding! Your " + pizza + " is ready."));

        System.out.println("I am leaving");
    }
}
