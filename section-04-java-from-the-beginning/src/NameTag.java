public class NameTag {
    public static void main(String[] args) {
        String name = "  emma brown  ".trim();
        String[] nameParts = name.split(" ");

        System.out.println("Length: " + name.length());
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("First name: " + nameParts[0]);
        System.out.println("Initials: " + nameParts[0].substring(0, 1).toUpperCase()
                + "." + nameParts[1].substring(0, 1).toUpperCase() + ".");
    }
}
