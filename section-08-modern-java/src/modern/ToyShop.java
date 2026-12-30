package modern;

import java.util.List;

public class ToyShop {
    public static void main(String[] args) {
        List.of(250, 90, 400, 60, 150).stream()
                .filter(price -> price >= 100)
                .sorted()
                .forEach(price -> System.out.println("Rs. " + price));
    }
}
