public class Magician extends Performer {
    public Magician(String name) {
        super(name);
    }

    @Override
    public void perform() {
        System.out.println(name + " shows a magic trick.");
    }

    @Override
    public int fee() {
        return 3000;
    }

    public void showRabbit() {
        System.out.println(name + " pulls a rabbit from the hat.");
    }
}
