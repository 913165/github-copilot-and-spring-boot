public class BusFare {
    public static void main(String[] args) {
        // Children under 5 travel free
        // Children from 5 to 12 pay half fare
        int age = 12;
        int fullFare = 40;
        int fare;

        if (age < 5) {
            fare = 0;
        } else if (age <= 12) {
            fare = fullFare / 2;
        } else {
            fare = fullFare;
        }

        System.out.println("Age: " + age);
        System.out.println("Bus fare: " + fare + " rupees");
    }
}
