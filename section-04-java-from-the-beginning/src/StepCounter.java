public class StepCounter {
    public static void main(String[] args) {
        int[] steps = {4200, 6800, 5100, 9300, 7600, 3900, 7900};
        int total = 0;
        int highest = steps[0];

        for (int step : steps) {
            total += step;
            if (step > highest) {
                highest = step;
            }
        }

        double average = (double) total / steps.length;

        System.out.println("Total steps: " + total);
        System.out.println("Average steps: " + average);
        System.out.println("Highest steps: " + highest);
    }
}
