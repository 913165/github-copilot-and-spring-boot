package patterns;

public class NewCheck {
    static String info(Object value) {
        return switch (value) {
            case String text -> "Length: " + text.length();
            case Integer number -> "Double: " + (number * 2);
            case null, default -> "unknown";
        };
    }

    public static void main(String[] args) {
        System.out.println(info("hello"));
        System.out.println(info(21));
        System.out.println(info(3.5));
    }
}
