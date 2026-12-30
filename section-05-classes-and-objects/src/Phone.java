public class Phone implements Chargeable {
    private String owner;

    public Phone(String owner) {
        this.owner = owner;
    }

    @Override
    public void charge(int minutes) {
        System.out.println(owner + "'s phone charges for " + minutes + " minutes.");
    }
}
