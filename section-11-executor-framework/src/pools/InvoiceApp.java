package pools;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class InvoiceApp {
    public static void main(String[] args) throws InterruptedException {
        List<Order> orders = List.of(
                new Order("Kavita", 1200), new Order("Oliver", 850),
                new Order("Sanjay", 0), new Order("Lucy", 2300),
                new Order("Mohan", 640), new Order("Peter", 1990));
        long start = System.nanoTime();
        int made = 0;
        int problems = 0;
        try (var pool = Executors.newFixedThreadPool(3)) {
            InvoiceMaker maker = new InvoiceMaker();
            List<Future<String>> results = new ArrayList<>();
            for (Order order : orders) {
                results.add(pool.submit(() -> maker.makeInvoice(order)));
            }
            for (Future<String> result : results) {
                try {
                    System.out.println(result.get());
                    made++;
                } catch (ExecutionException e) {
                    System.out.println("Problem: " + e.getCause().getMessage());
                    problems++;
                }
            }
        }
        System.out.println("Invoices made: " + made);
        System.out.println("Problems: " + problems);
        System.out.println("Time: " + (System.nanoTime() - start) / 1_000_000 + " ms");
    }
}
