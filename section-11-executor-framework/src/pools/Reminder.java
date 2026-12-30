package pools;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Reminder {
    public static void main(String[] args) throws InterruptedException {
        var pool = Executors.newScheduledThreadPool(2);
        try {
            pool.schedule(() -> System.out.println("Drink water"),
                    1, TimeUnit.SECONDS);
            pool.scheduleAtFixedRate(() -> System.out.println("Tick"),
                    1, 1, TimeUnit.SECONDS);
            Thread.sleep(3500);
        } finally {
            pool.shutdownNow();
        }
    }
}
