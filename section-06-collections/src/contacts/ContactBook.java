package contacts;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.TreeMap;

public class ContactBook {
    private final TreeMap<String, Contact> contacts = new TreeMap<>();
    private final Deque<String> lastSeen = new ArrayDeque<>();

    public boolean add(Contact contact) {
        if (contacts.containsKey(contact.name())) {
            return false;
        }
        contacts.put(contact.name(), contact);
        return true;
    }

    public Contact find(String name) {
        Contact contact = contacts.get(name);
        if (contact != null) {
            lastSeen.remove(name);
            lastSeen.addFirst(name);
            if (lastSeen.size() > 3) {
                lastSeen.removeLast();
            }
        }
        return contact;
    }

    public boolean remove(String name) {
        return contacts.remove(name) != null;
    }

    public List<String> getLastSeen() {
        return new ArrayList<>(lastSeen);
    }

    public TreeMap<String, List<String>> groupByCity() {
        TreeMap<String, List<String>> groups = new TreeMap<>();
        for (Contact contact : contacts.values()) {
            groups.computeIfAbsent(contact.city(),
                            city -> new ArrayList<>())
                    .add(contact.name());
        }
        return groups;
    }

    @Override
    public String toString() {
        return contacts.values().toString();
    }
}
