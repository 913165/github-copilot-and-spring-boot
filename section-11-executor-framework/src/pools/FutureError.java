package pools;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class FutureError {
    public static void main(String[] args) throws InterruptedException {
        try (var pool = Executors.newSingleThreadExecutor()) {
            Callable<String> task = () -> {
                throw new IllegalStateException("Page is missing");
            };
            var result = pool.submit(task);
            Thread.sleep(500);
            System.out.println("Nothing happened?");
            try {
                System.out.println(result.get());
            } catch (ExecutionException e) {
                System.out.println(e.getCause().getMessage());
            }
        }
    }
}
