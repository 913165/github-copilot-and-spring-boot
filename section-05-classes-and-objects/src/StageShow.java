public class StageShow {
    public static void main(String[] args) {
        Performer[] performers = {
            new Singer("Sophia"),
            new Magician("Oliver"),
            new Dancer("Nina")
        };

        int total = 0;

        for (Performer performer : performers) {
            performer.perform();

            if (performer instanceof Magician magician) {
                magician.showRabbit();
            }

            total += performer.fee();
        }

        System.out.println("Total: " + total + " rupees");
    }
}
