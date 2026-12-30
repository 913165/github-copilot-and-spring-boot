package threads;

public class SlowBreakfast {
    static void makeTea() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("Tea is ready");
    }

    static void makeToast() throws InterruptedException {
        Thread.sleep(3000);
        System.out.println("Toast is ready");
    }

    public static void main(String[] args) throws InterruptedException {
        long start = System.nanoTime();
        makeTea();
        makeToast();
        System.out.printf("%.3f seconds%n", (System.nanoTime() - start) / 1e9);
    }
}
