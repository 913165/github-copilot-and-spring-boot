package sets;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ThreeOrders {
    public static void main(String[] args) {
        List<String> cities = new ArrayList<>(
                List.of("Pune", "Delhi", "Agra", "Mumbai", "Delhi"));

        Set<String> hashSet = new HashSet<>(cities);
        Set<String> linkedHashSet = new LinkedHashSet<>(cities);
        Set<String> treeSet = new TreeSet<>(cities);

        System.out.println("HashSet: " + hashSet);
        System.out.println("LinkedHashSet: " + linkedHashSet);
        System.out.println("TreeSet: " + treeSet);
    }
}
