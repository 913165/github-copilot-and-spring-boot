public class PasswordCheck {
    public static String checkPassword(String password) {
        boolean hasSpace = false;
        boolean hasCapital = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);

            if (character == ' ') {
                hasSpace = true;
            }
            if (Character.isUpperCase(character)) {
                hasCapital = true;
            }
            if (Character.isDigit(character)) {
                hasDigit = true;
            }
        }

        if (password.length() < 8) {
            return "Too short";
        }
        if (hasSpace) {
            return "Spaces are not allowed";
        }
        if (!hasCapital) {
            return "Add a capital letter";
        }
        if (!hasDigit) {
            return "Add a digit";
        }

        return "Strong password";
    }

    public static void main(String[] args) {
        System.out.println(checkPassword("rain7"));
        System.out.println(checkPassword("monsoon2026"));
        System.out.println(checkPassword("Blue Moon 77"));
        System.out.println(checkPassword("Monsoon2026"));
    }
}
