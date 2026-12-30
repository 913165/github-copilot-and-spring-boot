package sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PriceSort {
    public static void main(String[] args) {
        List<Integer> prices = new ArrayList<>(
                List.of(450, 99, 1200, 300));
        List<String> names = new ArrayList<>(
                List.of("Ryan", "Alice", "Zoe", "Ben"));

        prices.sort(Comparator.naturalOrder());
        System.out.println(prices);

        prices.sort(Comparator.reverseOrder());
        System.out.println(prices);

        names.sort(Comparator.naturalOrder());
        System.out.println(names);
    }
}
