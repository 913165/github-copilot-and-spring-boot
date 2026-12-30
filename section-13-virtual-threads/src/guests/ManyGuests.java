package guests;

public class ManyGuests {
    public static void main(String[] args) throws InterruptedException {
        long start = System.nanoTime();
        Thread[] threads = new Thread[10_000];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = Thread.startVirtualThread(() -> {
                try {
                    Thread.sleep(1_000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println("Guest interrupted");
                }
            });
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Threads: " + threads.length);
        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }
}
