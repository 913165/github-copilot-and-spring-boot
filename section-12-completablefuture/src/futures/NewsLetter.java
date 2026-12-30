package futures;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class NewsLetter {
    public static void main(String[] args) {
        try (var pool = Executors.newFixedThreadPool(2)) {
            var tasks = new CompletableFuture<?>[3];
            String[] names = {"Victor", "Hannah", "Leo"};
            for (int i = 0; i < names.length; i++) {
                String name = names[i];
                tasks[i] = CompletableFuture.runAsync(() -> {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(e);
                    }
                    System.out.println("Sent to " + name + " by "
                            + Thread.currentThread().getName());
                }, pool);
            }
            CompletableFuture.allOf(tasks).join();
        }
    }
}
