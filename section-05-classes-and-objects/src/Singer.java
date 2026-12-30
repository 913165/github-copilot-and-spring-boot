public class Singer extends Performer {
    public Singer(String name) {
        super(name);
    }

    @Override
    public void perform() {
        System.out.println(name + " sings a song.");
    }

    @Override
    public int fee() {
        return 5000;
    }
}
