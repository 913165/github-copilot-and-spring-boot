package closing;

public class Door implements AutoCloseable {
    private final String name;

    public Door(String name) {
        this.name = name;
        System.out.println(name + " opened");
    }

    @Override
    public void close() {
        System.out.println(name + " closed");
    }
}
