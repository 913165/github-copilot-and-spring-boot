package guests;

public class WhoAmI {
    static final ScopedValue<String> USER = ScopedValue.newInstance();

    public static void main(String[] args) {
        ScopedValue.where(USER, "Anita").run(WhoAmI::greet);
        System.out.println(USER.isBound());
    }

    static void greet() {
        System.out.println("Hello " + USER.get());
    }
}
