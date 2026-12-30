public class TokenDemo {
    public static void main(String[] args) {
        Token asha = new Token("Asha");
        Token peter = new Token("Peter");
        Token nisha = new Token("Nisha");

        asha.show();
        peter.show();
        nisha.show();

        System.out.println("Total tokens: " + Token.getCount());
    }
}
