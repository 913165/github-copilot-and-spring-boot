package threads;

public class FastBreakfast {
    static void makeTea() {
        try {
            Thread.sleep(2000);
            System.out.println("Tea is ready");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static void makeToast() {
        try {
            Thread.sleep(3000);
            System.out.println("Toast is ready");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        long start = System.nanoTime();
        Thread tea = new Thread(FastBreakfast::makeTea);
        Thread toast = new Thread(FastBreakfast::makeToast);
        tea.start();
        toast.start();
        tea.join();
        toast.join();
        System.out.printf("%.3f seconds%n", (System.nanoTime() - start) / 1e9);
    }
}
