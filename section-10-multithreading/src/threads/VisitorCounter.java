package threads;

import java.util.concurrent.atomic.AtomicInteger;

public class VisitorCounter {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger visitors = new AtomicInteger();
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    visitors.incrementAndGet();
                }
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        System.out.println(visitors.get());
    }
}
