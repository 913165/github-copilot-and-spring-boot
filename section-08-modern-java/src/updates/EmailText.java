package updates;

public class EmailText {
    public static void main(String[] args) {
        String email = """
                Dear %s,

                Your order %d is ready.
                You can collect it until %s.

                Best regards,
                City Shop
                """.formatted("Jennifer", 1204, "Friday");

        System.out.print(email);
    }
}
