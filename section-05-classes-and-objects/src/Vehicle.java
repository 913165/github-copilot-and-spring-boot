public abstract class Vehicle {
    protected String owner;

    public Vehicle(String owner) {
        this.owner = owner;
    }

    public void park() {
        System.out.println(owner + " parks at the station.");
    }

    public abstract void start();
}
