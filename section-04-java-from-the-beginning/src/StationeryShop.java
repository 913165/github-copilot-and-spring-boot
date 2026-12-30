import java.util.Locale;
import java.util.Scanner;

public class StationeryShop {
    static String[] items = {"Notebook", "Pen", "Geometry Box", "Crayons"};
    static int[] prices = {60, 15, 120, 80};

    static void showMenu() {
        for (int i = 0; i < items.length; i++) {
            System.out.println((i + 1) + ". " + items[i] + " - Rs. " + prices[i]);
        }
    }

    static int lineTotal(int itemNumber, int quantity) {
        return prices[itemNumber - 1] * quantity;
    }

    static int discountPercent(String card) {
        return switch (card.trim().toLowerCase(Locale.ROOT)) {
            case "gold" -> 10;
            case "silver" -> 5;
            default -> 0;
        };
    }

    static int readNumber(Scanner scanner, String question) {
        while (true) {
            System.out.print(question);
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                scanner.nextLine();
                return number;
            }
            System.out.println("Please enter a whole number.");
            scanner.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = scanner.nextLine();

        System.out.println("Welcome, " + name + "!");
        showMenu();

        int total = 0;

        while (true) {
            int itemNumber = readNumber(scanner, "Enter item number (0 to finish): ");

            if (itemNumber == 0) {
                break;
            }

            if (itemNumber < 1 || itemNumber > items.length) {
                System.out.println("Invalid item number.");
                continue;
            }

            int quantity = readNumber(scanner, "Enter quantity: ");

            if (quantity < 1) {
                System.out.println("Quantity must be at least 1.");
                continue;
            }

            int amount = lineTotal(itemNumber, quantity);
            total += amount;

            System.out.println(items[itemNumber - 1] + " x " + quantity + " - Rs. " + amount);
        }

        System.out.print("Enter member card (gold, silver or none): ");
        String card = scanner.nextLine();

        double discount = total * (discountPercent(card) / 100.0);
        double amountToPay = total - discount;

        System.out.println("Total: Rs. " + total);
        System.out.printf("Discount: Rs. %.2f%n", discount);
        System.out.printf("Amount to pay: Rs. %.2f%n", amountToPay);

        scanner.close();
    }
}
