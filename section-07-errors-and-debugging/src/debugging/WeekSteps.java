package debugging;

public class WeekSteps {
    public static double average(int[] steps) {
        int total = 0;

        for (int i = 0; i < steps.length; i++) {
            total += steps[i];
        }

        return (double) total / steps.length;
    }

    public static void main(String[] args) {
        int[] steps = {9000, 4000, 7000, 5000, 8000, 6000, 10000};
        System.out.println(average(steps));
    }
}
