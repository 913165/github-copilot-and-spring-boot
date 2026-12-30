public class BillMaker {
    public static double printItem(String name, int quantity,
            double price) {
        double total = price * quantity;
        System.out.println(name + ": " + quantity + " x " + price + " = " + total + " rupees");
        return total;
    }

    public static void main(String[] args) {
        System.out.println("Shop Bill");
        double subtotal = printItem("Rice", 2, 50.0)
                + printItem("Soap", 3, 25.0)
                + printItem("Tea", 1, 120.0);
        double tax = subtotal * 0.05;

        System.out.println("Subtotal: " + subtotal + " rupees");
        System.out.println("Tax (5%): " + tax + " rupees");
        System.out.println("Total: " + (subtotal + tax) + " rupees");
    }
}
