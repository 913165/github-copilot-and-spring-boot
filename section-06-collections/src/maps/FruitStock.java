package maps;

import java.util.HashMap;
import java.util.Map;

public class FruitStock {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Mango", 40);
        stock.put("Apple", 25);
        stock.put("Banana", 60);

        stock.put("Mango", stock.get("Mango") - 5);
        stock.remove("Banana");

        System.out.println("Stock: " + stock);
        System.out.println("Apple stock: " + stock.get("Apple"));
        System.out.println("Has Grapes: "
                + stock.containsKey("Grapes"));
        System.out.println("Grapes stock: "
                + stock.getOrDefault("Grapes", 0));
    }
}
