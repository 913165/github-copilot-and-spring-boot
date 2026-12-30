import java.util.Scanner;

public class ShopCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int itemCount = 0;
        int total = 0;
        int highestPrice = 0;

        while (true) {
            int price = scanner.nextInt();

            if (price == 0) {
                break;
            }

            if (price < 0) {
                System.out.println("Wrong price");
                continue;
            }

            itemCount++;
            total += price;

            if (price > highestPrice) {
                highestPrice = price;
            }
        }

        System.out.println("Items: " + itemCount);
        System.out.println("Total: Rs. " + total);
        System.out.println("Highest price: Rs. " + highestPrice);
    }
}
