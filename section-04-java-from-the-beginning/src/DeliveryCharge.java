import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter order amount in rupees: ");
        int orderAmount = scanner.nextInt();

        int deliveryCharge;
        if (orderAmount >= 500) {
            deliveryCharge = 0;
        } else if (orderAmount >= 200) {
            deliveryCharge = 30;
        } else {
            deliveryCharge = 50;
        }

        System.out.println("Delivery charge: Rs. " + deliveryCharge);
        System.out.println("Total to pay: Rs. "
                + (orderAmount + deliveryCharge));
    }
}
