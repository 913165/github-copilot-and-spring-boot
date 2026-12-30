package closing;

import java.io.FileWriter;
import java.io.IOException;

public class DiaryOld {
    public static void main(String[] args) {
        FileWriter writer = null;

        try {
            writer = new FileWriter("diary.txt");
            writer.write("Learned about files today");
            System.out.println("Saved");
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException exception) {
                    System.out.println(exception.getMessage());
                }
            }
        }
    }
}
