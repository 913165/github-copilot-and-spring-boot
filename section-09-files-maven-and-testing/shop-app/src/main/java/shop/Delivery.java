package shop;

public class Delivery {
    public static int fee(int amount) {
        return amount >= 500 ? 0 : 40;
    }
}
