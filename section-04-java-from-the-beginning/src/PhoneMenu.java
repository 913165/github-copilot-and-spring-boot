import java.util.Scanner;

public class PhoneMenu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Press a number:");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1 -> System.out.println("Your balance is Rs. 250.");
            case 2 -> System.out.println("Recharge is done.");
            case 3 -> System.out.println("Calling our team.");
            default -> System.out.println("Wrong choice, please try again.");
        }

        scanner.close();
    }
}
