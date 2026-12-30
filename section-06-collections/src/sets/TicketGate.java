package sets;

import java.util.HashSet;
import java.util.Set;

public class TicketGate {
    public static void main(String[] args) {
        Set<String> usedTickets = new HashSet<>();
        String[] scans = {"T5", "T2", "T9", "T2", "T5"};

        for (String ticket : scans) {
            if (usedTickets.add(ticket)) {
                System.out.println("Welcome: " + ticket);
            } else {
                System.out.println("Ticket already used: " + ticket);
            }
        }

        System.out.println("Number of guests: " + usedTickets.size());
    }
}
