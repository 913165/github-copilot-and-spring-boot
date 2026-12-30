public class Dancer extends Performer {
    public Dancer(String name) {
        super(name);
    }

    @Override
    public void perform() {
        System.out.println(name + " dances.");
    }

    @Override
    public int fee() {
        return 4000;
    }
}
