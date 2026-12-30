public class SavingsPlan {
    public static void main(String[] args) {
        int totalSavings = 0;

        for (int month = 1; month <= 6; month++) {
            totalSavings += 500;
            System.out.println("Month " + month + ": Rs. " + totalSavings);
        }
    }
}
