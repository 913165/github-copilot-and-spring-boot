public class DiscountBill {
    public static void printBill(int bill) {
        int discount = 0;

        if (bill >= 1000) {
            discount = bill * 10 / 100;
        }

        int finalAmount = bill - discount;

        System.out.println("Bill: " + bill + " rupees");
        System.out.println("Discount: " + discount + " rupees");
        System.out.println("Final amount: " + finalAmount + " rupees");
        System.out.println();
    }

    public static void main(String[] args) {
        printBill(1200);
        printBill(800);
    }
}
