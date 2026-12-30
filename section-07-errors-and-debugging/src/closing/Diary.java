package closing;

import java.io.FileWriter;
import java.io.IOException;

public class Diary {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("diary.txt")) {
            writer.write("Learned about files today");
            System.out.println("Saved");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
