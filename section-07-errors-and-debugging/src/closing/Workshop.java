package closing;

public class Workshop {
    public static void repair(boolean broken) {
        System.out.println("Light on");

        try {
            if (broken) {
                throw new IllegalStateException("Machine is broken");
            }

            System.out.println("Work done");
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        } finally {
            System.out.println("Light off");
        }
    }

    public static void main(String[] args) {
        repair(false);
        System.out.println();
        repair(true);
    }
}
