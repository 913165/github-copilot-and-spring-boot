package modern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ToyShopOld {
    public static void main(String[] args) {
        List<Integer> prices = Arrays.asList(250, 90, 400, 60, 150);
        List<Integer> selected = new ArrayList<Integer>();

        for (int price : prices) {
            if (price >= 100) {
                selected.add(price);
            }
        }

        Collections.sort(selected);

        for (int price : selected) {
            System.out.println("Rs. " + price);
        }
    }
}
