package contacts;

public class ContactApp {
    public static void main(String[] args) {
        ContactBook book = new ContactBook();
        book.add(new Contact("Diana", "98200", "Mumbai"));
        book.add(new Contact("Jack", "77100", "London"));
        book.add(new Contact("Victor", "98330", "Mumbai"));
        book.add(new Contact("Olivia", "77450", "London"));

        System.out.println("Added Diana again: "
                + book.add(new Contact("Diana", "98200", "Mumbai")));

        Contact jack = book.find("Jack");
        book.find("Diana");
        book.find("Victor");
        book.find("Jack");
        book.find("Olivia");

        System.out.println("Jack's phone: " + jack.phone());
        System.out.println("Last seen: " + book.getLastSeen());
        System.out.println("Groups: " + book.groupByCity());
        System.out.println("Contact book: " + book);
    }
}
