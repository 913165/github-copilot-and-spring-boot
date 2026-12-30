package patterns;

public class PaymentDesk {
    static String describe(Payment payment) {
        return switch (payment) {
            case Card(String digits) -> "Card ending in " + digits;
            case Cash(int amount) when amount > 2000 -> "Please check the note";
            case Cash(int amount) -> "Cash: " + amount;
            case Upi(String id) -> "UPI: " + id;
        };
    }

    public static void main(String[] args) {
        System.out.println(describe(new Card("4417")));
        System.out.println(describe(new Cash(500)));
        System.out.println(describe(new Cash(5000)));
        System.out.println(describe(new Upi("neha@bank")));
    }
}
