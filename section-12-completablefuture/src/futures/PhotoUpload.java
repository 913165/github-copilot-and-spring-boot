package futures;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class PhotoUpload {
    public static void main(String[] args) {
        List<String> files = List.of("cat.jpg", "dog.jpg", "sun.jpg", "tree.jpg");
        var uploads = files.stream()
                .map(file -> CompletableFuture.supplyAsync(() -> upload(file)))
                .toList();
        CompletableFuture.allOf(uploads.toArray(new CompletableFuture<?>[0])).join();
        int total = uploads.stream().mapToInt(CompletableFuture::join).sum();
        System.out.println("Total size: " + total);
    }

    private static int upload(String file) {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        return file.length() * 100;
    }
}
