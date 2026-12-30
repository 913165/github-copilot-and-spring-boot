package guests;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PoolOrVirtual {
    public static void main(String[] args) throws Exception {
        System.out.println("Pool: "
                + run(Executors.newFixedThreadPool(100)) + " ms");
        System.out.println("Virtual: "
                + run(Executors.newVirtualThreadPerTaskExecutor()) + " ms");
    }

    static long run(ExecutorService executor) throws Exception {
        long start = System.nanoTime();
        try (executor) {
            List<Callable<Void>> tasks = Collections.nCopies(2_000, () -> {
                Thread.sleep(100);
                return null;
            });
            for (var result : executor.invokeAll(tasks)) {
                result.get();
            }
        }
        return (System.nanoTime() - start) / 1_000_000;
    }
}
