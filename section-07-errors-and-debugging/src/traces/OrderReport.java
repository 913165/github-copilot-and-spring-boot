package traces;

import java.util.List;

public class OrderReport {
    public static void main(String[] args) {
        printReport();
    }

    public static void printReport() {
        List<Integer> orders = List.of();
        try {
            System.out.println(averagePrice(900, orders));
        } catch (ArithmeticException exception) {
            throw new IllegalStateException(
                    "Report failed for Monday", exception);
        }
    }

    public static int averagePrice(int total, List<Integer> orders) {
        return orders.isEmpty() ? 0 : total / orders.size();
    }
}
