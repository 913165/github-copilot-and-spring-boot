package pools;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class CpuTest {
    static int countPrimes() {
        int count = 0;
        for (int n = 2; n <= 200000; n++) {
            boolean prime = true;
            for (int d = 2; d <= n / d; d++) {
                if (n % d == 0) {
                    prime = false;
                    break;
                }
            }
            if (prime) count++;
        }
        return count;
    }

    static void test(int size) throws Exception {
        long start = System.nanoTime();
        try (var pool = Executors.newFixedThreadPool(size)) {
            var tasks = new ArrayList<Callable<Integer>>();
            for (int i = 0; i < 40; i++) tasks.add(CpuTest::countPrimes);
            for (var result : pool.invokeAll(tasks)) result.get();
        }
        System.out.println(size + " threads: "
                + (System.nanoTime() - start) / 1_000_000 + " ms");
    }

    public static void main(String[] args) throws Exception {
        test(1);
        test(Runtime.getRuntime().availableProcessors());
        test(100);
    }
}
