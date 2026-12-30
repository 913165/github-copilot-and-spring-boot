public class CardShop {
    public static void main(String[] args) {
        TravelCard riyaCard = new TravelCard("Riya", 500);
        TravelCard tomCard = new TravelCard("Tom", 100);
        TravelCard nehaCard = new TravelCard("  Neha  ");

        riyaCard.show();
        tomCard.show();
        nehaCard.show();
    }
}
