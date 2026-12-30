package looping;

import java.util.List;

public class ShoppingLoop {
    public static void main(String[] args) {
        List<String> items = List.of("Milk", "Bread", "Eggs");

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i));
        }

        for (String item : items) {
            System.out.println(item);
        }

        items.forEach(System.out::println);
    }
}
