import java.util.Scanner;

public class CabFare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter passenger name: ");
        String name = scanner.nextLine();

        System.out.print("Enter distance in whole kilometres: ");
        int distance = scanner.nextInt();

        int fare = distance * 18;
        System.out.println(name + " " + fare + " rupees");

        scanner.close();
    }
}
