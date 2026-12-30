package pools;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class ExamCheck {
    static Callable<Integer> check(int points) {
        return () -> {
            Thread.sleep(1000);
            return points;
        };
    }

    public static void main(String[] args) throws Exception {
        try (var pool = Executors.newFixedThreadPool(2)) {
            var martin = pool.submit(check(78));
            var olivia = pool.submit(check(91));
            System.out.println("Waiting");
            System.out.println("Martin " + martin.get());
            System.out.println("Olivia " + olivia.get());
        }
    }
}
