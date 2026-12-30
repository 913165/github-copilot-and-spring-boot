package lists;

import java.util.ArrayList;
import java.util.List;

public class PlaylistReport {
    public static int total(List<Song> songs) {
        int seconds = 0;
        for (Song song : songs) {
            seconds += song.seconds();
        }
        return seconds;
    }

    public static Song longest(List<Song> songs) {
        Song longest = songs.get(0);
        for (Song song : songs) {
            if (song.seconds() > longest.seconds()) {
                longest = song;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        List<Song> songs = new ArrayList<>();
        songs.add(new Song("Sunrise", 180));
        songs.add(new Song("Rainy Day", 245));
        songs.add(new Song("Highway", 210));

        int seconds = total(songs);
        System.out.println("Songs: " + songs.size());
        System.out.println("Total: " + seconds / 60 + " min "
                + seconds % 60 + " sec");
        System.out.println("Longest: " + longest(songs).title());
    }
}
