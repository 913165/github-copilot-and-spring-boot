package threads;

import java.util.concurrent.CountDownLatch;

public class StressTest {
    public static void main(String[] args) throws InterruptedException {
        int wrong = 0;
        for (int round = 0; round < 100; round++) {
            TicketOffice office = new TicketOffice();
            CountDownLatch start = new CountDownLatch(1);
            Thread[] threads = new Thread[8];
            for (int i = 0; i < threads.length; i++) {
                String name = "Customer " + i;
                threads[i] = new Thread(() -> {
                    try {
                        start.await();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    office.book(name);
                });
                threads[i].start();
            }
            start.countDown();
            for (Thread thread : threads) thread.join();
            if (office.getSeats() != 0) wrong++;
        }
        System.out.println("Wrong rounds: " + wrong);
    }
}
