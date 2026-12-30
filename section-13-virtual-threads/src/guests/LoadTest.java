package guests;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

public class LoadTest {
    public static void main(String[] args) {
        long start = System.nanoTime();

        try (var client = HttpClient.newHttpClient()) {
            var request = HttpRequest
                    .newBuilder(URI.create("http://localhost:8080/order"))
                    .GET().build();
            var requests = IntStream.range(0, 500)
                    .mapToObj(i -> client.sendAsync(request,
                            HttpResponse.BodyHandlers.ofString()))
                    .toList();

            CompletableFuture.allOf(
                    requests.toArray(CompletableFuture<?>[]::new)).join();
            long ok = requests.stream().map(CompletableFuture::join)
                    .filter(response -> response.statusCode() == 200
                            && response.body().equals("OK"))
                    .count();

            System.out.println("OK: " + ok);
            System.out.println("Milliseconds: "
                    + (System.nanoTime() - start) / 1_000_000);
        }
    }
}
