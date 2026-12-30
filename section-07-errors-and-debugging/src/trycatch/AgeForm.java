package trycatch;

public class AgeForm {
    public static int readAge(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException exception) {
            System.out.println("Please write a number");
            System.out.println(text);
            return -1;
        }
    }

    public static void main(String[] args) {
        System.out.println(readAge("25"));
        System.out.println(readAge("twenty"));
        System.out.println("Form closed");
    }
}
