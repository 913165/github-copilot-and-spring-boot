public class WaterTank {
    private String name;
    private int litres;

    public WaterTank(String name, int litres) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name.");
            this.name = "Unnamed";
        } else {
            this.name = name;
        }

        if (litres < 0) {
            System.out.println("Invalid litres.");
            this.litres = 0;
        } else {
            this.litres = litres;
        }
    }

    public String getName() {
        return name;
    }

    public int getLitres() {
        return litres;
    }

    public void fill(int amount) {
        if (amount < 0) {
            System.out.println("Invalid amount.");
            return;
        }

        litres = litres + amount;
    }

    public void drain(int amount) {
        if (amount < 0) {
            System.out.println("Invalid amount.");
            return;
        }

        if (amount > litres) {
            System.out.println("Not enough water.");
            return;
        }

        litres = litres - amount;
    }
}
