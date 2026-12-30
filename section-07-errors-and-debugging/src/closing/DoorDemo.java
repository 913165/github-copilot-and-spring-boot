package closing;

public class DoorDemo {
    public static void main(String[] args) {
        try (Door garden = new Door("Garden");
             Door kitchen = new Door("Kitchen")) {
            System.out.println("Inside the house");
        }
    }
}
