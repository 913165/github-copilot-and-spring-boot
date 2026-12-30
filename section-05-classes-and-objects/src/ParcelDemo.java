public class ParcelDemo {
    public static void main(String[] args) {
        Parcel first = new Parcel("Lucas", "Olivia", 2);
        Parcel copy = new Parcel("Lucas", "Olivia", 2);

        System.out.println(first);
        System.out.println(first.receiver());
        System.out.println("Price in rupees: " + first.price());
        System.out.println("Same parcel: " + first.equals(copy));
    }
}
