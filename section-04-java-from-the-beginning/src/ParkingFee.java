public class ParkingFee {
    public static int calculateFee(int hours) {
        return hours * 20;
    }

    public static void main(String[] args) {
        System.out.println("Fee for 2 hours: " + calculateFee(2) + " rupees");
        System.out.println("Fee for 5 hours: " + calculateFee(5) + " rupees");
        System.out.println("Fee for 8 hours: " + calculateFee(8) + " rupees");
    }
}
