package guests;

public class FirstVirtual {
    public static void main(String[] args) throws InterruptedException {
        Runnable show = () -> {
            Thread t = Thread.currentThread();
            System.out.println(t.getName() + " " + t.isVirtual() + " " + t.isDaemon());
        };

        Thread first = Thread.startVirtualThread(show);
        Thread second = Thread.ofVirtual().name("guest-1").start(show);

        first.join();
        second.join();
    }
}
