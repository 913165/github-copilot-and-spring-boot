package threads;

public class FirstThread {
    public static void main(String[] args) throws InterruptedException {
        Thread kitchen = new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    System.out.println(Thread.currentThread().getName()
                            + ": Cutting vegetables " + i);
                    Thread.sleep(300);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "kitchen");
        kitchen.start();
        for (int i = 1; i <= 3; i++) {
            System.out.println(Thread.currentThread().getName()
                    + ": Laying the table " + i);
            Thread.sleep(300);
        }
    }
}
