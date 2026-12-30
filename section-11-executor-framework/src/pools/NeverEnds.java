package pools;

import java.util.concurrent.Executors;

public class NeverEnds {
    public static void main(String[] args) {
        var pool = Executors.newFixedThreadPool(2);
        pool.submit(() -> System.out.println("Work is done"));
        System.out.println("Main is finished");
    }
}
