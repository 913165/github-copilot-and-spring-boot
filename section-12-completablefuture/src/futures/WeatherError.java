package futures;

import java.util.concurrent.CompletableFuture;

public class WeatherError {
    public static void main(String[] args) {
        CompletableFuture<String> weather = CompletableFuture.supplyAsync(() -> {
            throw new IllegalStateException("Weather service is down");
        });
        String result = weather.exceptionally(error -> {
            System.out.println(error.getCause().getMessage());
            return "No weather today";
        }).join();
        System.out.println(result);
    }
}
