public class ShopBill {
    public static void main(String[] args) {
        int notebookCost = 3 * 40;
        int penCost = 25;
        int total = notebookCost + penCost;
        int discountedTotal = total - 20;

        System.out.println("Notebook cost: " + notebookCost + " rupees");
        System.out.println("Total: " + total + " rupees");
        System.out.println("Total after discount: " + discountedTotal + " rupees");

        int share = discountedTotal / 2;
        int remainder = discountedTotal % 2;
        double exactShare = discountedTotal / 2.0;

        System.out.println("Share (int): " + share + " rupees");
        System.out.println("Remainder (int): " + remainder + " rupee");
        System.out.println("Exact share (double): " + exactShare + " rupees");
    }
}
