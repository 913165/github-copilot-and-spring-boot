public class PrepaidMeter {
    private String owner;
    private int units;

    public PrepaidMeter(String owner) {
        this.owner = owner;
        this.units = 0;
    }

    public String getOwner() {
        return owner;
    }

    public int getUnits() {
        return units;
    }

    public void setOwner(String owner) {
        if (owner == null || owner.trim().isEmpty()) {
            System.out.println("Name cannot be blank");
        } else {
            this.owner = owner;
        }
    }

    public void recharge(int rupees) {
        if (rupees <= 0) {
            System.out.println("Wrong amount");
        } else {
            units += rupees / 8;
        }
    }

    public void use(int unitsUsed) {
        if (unitsUsed < 0) {
            System.out.println("Wrong usage");
        } else if (unitsUsed > units) {
            System.out.println("Not enough units");
        } else {
            units -= unitsUsed;
        }
    }
}
