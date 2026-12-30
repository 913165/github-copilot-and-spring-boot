package maps;

import java.util.HashMap;
import java.util.Map;

public class IceCreamVotes {
    public static void main(String[] args) {
        String[] votes = {
                "Chocolate", "Mango", "Vanilla",
                "Mango", "Chocolate", "Mango"};
        Map<String, Integer> counts = new HashMap<>();

        for (String flavour : votes) {
            counts.merge(flavour, 1, Integer::sum);
        }

        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            System.out.println(entry.getKey()
                    + ": " + entry.getValue());
        }
    }
}
