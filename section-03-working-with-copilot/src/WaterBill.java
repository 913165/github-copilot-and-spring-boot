public class WaterBill {
    public static void printBill(int units) {
        int unitsAtFiveRupees = Math.min(units, 10);
        int unitsAtEightRupees = units - unitsAtFiveRupees;

        int firstPart = unitsAtFiveRupees * 5;
        int secondPart = unitsAtEightRupees * 8;
        int totalBill = firstPart + secondPart;

        System.out.println("Water bill for " + units + " units:");
        System.out.println(unitsAtFiveRupees + " units x 5 rupees = " + firstPart + " rupees");
        System.out.println(unitsAtEightRupees + " units x 8 rupees = " + secondPart + " rupees");
        System.out.println("Total bill = " + totalBill + " rupees");
        System.out.println();
    }

    public static void main(String[] args) {
        printBill(14);
        printBill(8);
    }
}
