package maps;

import java.util.HashMap;
import java.util.Map;

public class MissingKey {
    public static void main(String[] args) {
        Map<String, Integer> stock = new HashMap<>();
        stock.put("Mango", 40);

        int grapesStock = stock.get("Grapes");
        System.out.println(grapesStock);
    }
}
