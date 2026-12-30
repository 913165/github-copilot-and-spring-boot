public class MeterDemo {
    public static void main(String[] args) {
        PrepaidMeter meter = new PrepaidMeter("Grace");

        meter.recharge(800);
        meter.use(30);
        meter.recharge(-500);
        meter.setOwner("Ishaan");

        System.out.println("Owner: " + meter.getOwner());
        System.out.println("Units: " + meter.getUnits());
    }
}
