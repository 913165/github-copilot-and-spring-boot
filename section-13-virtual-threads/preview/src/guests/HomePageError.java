package guests;

import java.util.concurrent.StructuredTaskScope;

public class HomePageError {
    public static void main(String[] args) throws Exception {
        long start = System.nanoTime();

        try (var scope = StructuredTaskScope.open()) {
            var profile = scope.fork(HomePageError::loadProfile);
            var orders = scope.fork(HomePageError::loadOrders);
            scope.join();
            System.out.println(profile.get());
            System.out.println(orders.get());
        } catch (StructuredTaskScope.FailedException e) {
            System.out.println(e.getCause().getMessage());
        }

        System.out.println("Seconds: " + (System.nanoTime() - start) / 1_000_000_000.0);
    }

    static String loadProfile() throws InterruptedException {
        Thread.sleep(500);
        throw new IllegalStateException("Profile not found");
    }

    static String loadOrders() throws InterruptedException {
        try {
            Thread.sleep(2_000);
            return "3 orders";
        } catch (InterruptedException e) {
            System.out.println("Orders stopped");
            throw e;
        }
    }
}
