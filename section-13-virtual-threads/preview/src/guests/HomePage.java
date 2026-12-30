package guests;

import java.util.concurrent.StructuredTaskScope;

public class HomePage {
    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();

        try (var scope = StructuredTaskScope.open()) {
            var profile = scope.fork(HomePage::loadProfile);
            var orders = scope.fork(HomePage::loadOrders);
            scope.join();

            System.out.println(profile.get());
            System.out.println(orders.get());
        }

        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }

    static String loadProfile() throws InterruptedException {
        Thread.sleep(1_000);
        return "Profile of Daniel";
    }

    static String loadOrders() throws InterruptedException {
        Thread.sleep(2_000);
        return "3 orders";
    }
}
