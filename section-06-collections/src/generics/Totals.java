package generics;

import java.util.List;

public class Totals {
    public static double sum(List<? extends Number> numbers) {
        double total = 0;

        for (Number number : numbers) {
            total += number.doubleValue();
        }

        return total;
    }

    public static void main(String[] args) {
        List<Integer> integers = List.of(10, 20, 30);
        List<Double> doubles = List.of(1.5, 2.5);

        System.out.println(sum(integers));
        System.out.println(sum(doubles));
    }
}
