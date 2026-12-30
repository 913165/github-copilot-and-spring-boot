public class Main {
    public static void main(String[] args) {
        // Print a canteen bill for 3 cups of tea at 15 rupees each
        // and 2 cookies at 20 rupees each, then print the total
        int teaPrice = 15;
        int cookiePrice = 20;
        int teaQuantity = 3;
        int cookieQuantity = 2;
        int teaTotal = teaPrice * teaQuantity;
        
        int cookieTotal = cookiePrice * cookieQuantity;
        int total = teaTotal + cookieTotal;
        System.out.println("Canteen Bill:");
        System.out.println("Tea: " + teaQuantity + " x " + teaPrice + " = " + teaTotal);
        System.out.println("Cookie: " + cookieQuantity + " x " + cookiePrice + " = " + cookieTotal);
        System.out.println("Total: " + total);
    }
}
