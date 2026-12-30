package lambdas;

public class DiscountShop {
    public static void main(String[] args) {
        Discount half = new Discount() {
            @Override
            public int apply(int price) {
                return price / 2;
            }
        };

        Discount tenOff = price -> price - 10;

        show("Half", 500, half);
        show("Ten off", 500, tenOff);
        show("20 percent off", 500, price -> price * 80 / 100);
    }

    static void show(String label, int price, Discount discount) {
        System.out.println(label + ": " + discount.apply(price));
    }
}
