public class CardShop {
    public static void main(String[] args) {
        TravelCard lilyCard = new TravelCard("Lily", 500);
        TravelCard tomCard = new TravelCard("Tom", 100);
        TravelCard noraCard = new TravelCard("  Nora  ");

        lilyCard.show();
        tomCard.show();
        noraCard.show();
    }
}
