package lists;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    public static void main(String[] args) {
        List<String> songs = new ArrayList<>();
        songs.add("Sunrise");
        songs.add("Rainy Day");
        songs.add("Highway");
        System.out.println(songs);

        songs.add(1, "Festival Night");
        System.out.println(songs);

        songs.set(3, "Long Highway");
        System.out.println(songs);

        songs.remove("Rainy Day");
        System.out.println(songs);

        System.out.println("First song: " + songs.get(0));
        System.out.println("Festival Night place: "
                + songs.indexOf("Festival Night"));
        System.out.println("Contains Sunrise: "
                + songs.contains("Sunrise"));
    }
}
