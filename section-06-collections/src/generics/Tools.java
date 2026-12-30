package generics;

import java.util.List;

public class Tools {
    public static <T> void printAll(List<T> items) {
        for (T item : items) {
            System.out.println("-" + item);
        }
    }

    public static <T> T last(List<T> items) {
        return items.get(items.size() - 1);
    }

    public static void main(String[] args) {
        List<String> cities = List.of("Goa", "Oslo");
        List<Integer> numbers = List.of(7, 8, 9);

        printAll(cities);
        System.out.println(last(cities));

        printAll(numbers);
        System.out.println(last(numbers));
    }
}
