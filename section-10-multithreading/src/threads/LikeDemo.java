package threads;

public class LikeDemo {
    public static void main(String[] args) throws InterruptedException {
        LikeCounter counter = new LikeCounter();
        Runnable task = () -> {
            for (int i = 0; i < 100000; i++) {
                counter.add();
            }
        };
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();
        second.join();
        System.out.println("Expected 200000");
        System.out.println("Real " + counter.get());
    }
}
