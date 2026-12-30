package looping;

import java.util.ArrayList;
import java.util.List;

public class ExpiredFood {
    record Food(String name, int daysLeft) {}

    public static void main(String[] args) {
        List<Food> foods = new ArrayList<>(List.of(
                new Food("Milk", -1),
                new Food("Bread", 3),
                new Food("Yogurt", -2),
                new Food("Cheese", 10)
        ));

        foods.removeIf(food -> food.daysLeft() < 0);

        System.out.println(foods);
    }
}
