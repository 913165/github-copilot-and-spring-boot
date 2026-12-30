public class Token {
    public static final String BANK = "Lotus Bank";
    private static int count = 0;

    private final int number;
    private final String name;

    public Token(String name) {
        count++;
        this.number = count;
        this.name = name;
    }

    public void show() {
        System.out.println(BANK + " - " + number + " - " + name);
    }

    public static int getCount() {
        return count;
    }
}
