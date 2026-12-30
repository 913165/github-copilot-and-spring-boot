public record Parcel(String sender, String receiver, int kg) {
    public Parcel {
        if (kg < 1 || kg > 50) {
            throw new IllegalArgumentException("Weight must be 1 to 50 kg.");
        }
    }

    public int price() {
        return kg * 60;
    }
}
