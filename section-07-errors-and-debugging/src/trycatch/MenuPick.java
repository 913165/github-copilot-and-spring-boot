package trycatch;

public class MenuPick {
    public static void order(String text) {
        String[] menu = {"Tea", "Coffee", "Juice"};

        try {
            int place = Integer.parseInt(text);
            System.out.println(menu[place]);
        } catch (NumberFormatException exception) {
            System.out.println("Please choose a number");
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Please choose a place from 0 to 2");
        }
    }

    public static void main(String[] args) {
        order("1");
        order("7");
        order("abc");
    }
}
