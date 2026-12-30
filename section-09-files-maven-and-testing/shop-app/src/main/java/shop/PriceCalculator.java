package shop;

public class PriceCalculator {
    public static int total(int price, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int subtotal = price * quantity;
        return quantity >= 10 ? subtotal * 90 / 100 : subtotal;
    }
}
