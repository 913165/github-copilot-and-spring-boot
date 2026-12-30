public class Performer {
    protected String name;

    public Performer(String name) {
        this.name = name;
    }

    public void perform() {
        System.out.println(name + " comes on the stage.");
    }

    public int fee() {
        return 1000;
    }
}
