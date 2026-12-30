public class ChargingStation {
    public static void main(String[] args) {
        ElectricScooter scooter = new ElectricScooter("Meera");
        Phone phone = new Phone("David");

        scooter.park();

        Chargeable[] devices = {scooter, phone};

        for (Chargeable device : devices) {
            device.charge(30);
            device.showFull();
        }

        scooter.start();
    }
}
