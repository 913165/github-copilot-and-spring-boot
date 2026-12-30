package choosing;

import java.util.ArrayList;
import java.util.List;

public class ClosedList {
    static class Team {
        private final List<String> members = new ArrayList<>();

        public void add(String member) {
            members.add(member);
        }

        public List<String> getMembers() {
            return List.copyOf(members);
        }
    }

    public static void main(String[] args) {
        Team team = new Team();
        team.add("Farhan");
        team.add("Chloe");

        List<String> members = team.getMembers();
        System.out.println(members);
        members.add("Hacker");
    }
}
