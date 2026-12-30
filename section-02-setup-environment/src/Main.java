public class Main {
    public static void main(String[] args) {
        // Print a canteen bill for 3 cups of tea at 15 rupees each
        // and 2 samosas at 20 rupees each, then print the total
        int teaPrice = 15;
        int samosaPrice = 20;
        int teaQuantity = 3;
        int samosaQuantity = 2;
        int teaTotal = teaPrice * teaQuantity;
        
        int samosaTotal = samosaPrice * samosaQuantity;
        int total = teaTotal + samosaTotal;
        System.out.println("Canteen Bill:");
        System.out.println("Tea: " + teaQuantity + " x " + teaPrice + " = " + teaTotal);
        System.out.println("Samosa: " + samosaQuantity + " x " + samosaPrice + " = " + samosaTotal);
        System.out.println("Total: " + total);
    }
}
