import java.util.Arrays;

public class GymMembers {
    public static void main(String[] args) {
        String[] names = {"Kavya", "Daniel", "Arun"};
        int[] monthsLeft = {12, 3, 6};

        Arrays.sort(names);

        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + " has " + monthsLeft[i] + " months left");
        }
    }
}
