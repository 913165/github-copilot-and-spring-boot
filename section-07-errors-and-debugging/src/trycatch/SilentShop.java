package trycatch;

public class SilentShop {
    public static void main(String[] args) {
        int price = 0;

        try {
            price = Integer.parseInt("12O");
        } catch (NumberFormatException exception) {
            System.out.println("Wrong price: "
                    + exception.getMessage());
        }

        System.out.println(price * 3);
    }
}
