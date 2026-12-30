public class ElectricScooter extends Vehicle implements Chargeable {
    public ElectricScooter(String owner) {
        super(owner);
    }

    @Override
    public void start() {
        System.out.println(owner + "'s scooter starts without any sound.");
    }

    @Override
    public void charge(int minutes) {
        System.out.println(owner + "'s scooter charges for " + minutes + " minutes.");
    }
}
