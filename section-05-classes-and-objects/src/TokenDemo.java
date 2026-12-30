public class TokenDemo {
    public static void main(String[] args) {
        Token alice = new Token("Alice");
        Token peter = new Token("Peter");
        Token nina = new Token("Nina");

        alice.show();
        peter.show();
        nina.show();

        System.out.println("Total tokens: " + Token.getCount());
    }
}
