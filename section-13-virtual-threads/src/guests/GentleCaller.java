package guests;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class GentleCaller {
    public static void main(String[] args) throws InterruptedException {
        var gate = new Semaphore(10);
        var inside = new AtomicInteger();
        var maximum = new AtomicInteger();
        var threads = new Thread[50];
        long start = System.nanoTime();

        for (int i = 0; i < threads.length; i++) {
            threads[i] = Thread.startVirtualThread(() -> {
                try {
                    gate.acquire();
                    try {
                        int current = inside.incrementAndGet();
                        maximum.accumulateAndGet(current, Math::max);
                        Thread.sleep(200);
                    } finally {
                        inside.decrementAndGet();
                        gate.release();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Caller interrupted");
                }
            });
        }

        for (Thread thread : threads) thread.join();
        System.out.println("Maximum: " + maximum.get());
        System.out.println("Milliseconds: " + (System.nanoTime() - start) / 1_000_000);
    }
}
