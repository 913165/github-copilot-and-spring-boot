package guests;

import java.util.concurrent.Executors;

public class HotelSearch {
    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var london = executor.submit(() -> search(12));
            var pune = executor.submit(() -> search(7));
            var leeds = executor.submit(() -> search(0));

            System.out.println("London: " + london.get());
            System.out.println("Pune: " + pune.get());
            System.out.println("Leeds: " + leeds.get());
        }

        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }

    static int search(int rooms) throws InterruptedException {
        Thread.sleep(1_000);
        return rooms;
    }
}
