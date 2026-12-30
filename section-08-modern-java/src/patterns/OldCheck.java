package patterns;

public class OldCheck {
    static String info(Object value) {
        if (value instanceof String) {
            String text = (String) value;
            return "Length: " + text.length();
        } else if (value instanceof Integer) {
            Integer number = (Integer) value;
            return "Double: " + (number * 2);
        } else {
            return "unknown";
        }
    }

    public static void main(String[] args) {
        System.out.println(info("hello"));
        System.out.println(info(21));
        System.out.println(info(3.5));
    }
}
