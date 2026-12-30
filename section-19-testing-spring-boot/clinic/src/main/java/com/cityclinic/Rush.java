package com.cityclinic;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;

public class Rush {
    public static void main(String[] args) throws Exception {
        var counts = new ConcurrentHashMap<Integer, Integer>();
        var start = new CountDownLatch(1);
        var tasks = new ArrayList<java.util.concurrent.Future<?>>();
        try (var client = HttpClient.newHttpClient();
             var pool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 50; i++) {
                int patient = i;
                tasks.add(pool.submit(() -> {
                    start.await();
                    String body = """
                            {"patient":"Patient %d",
                            "doctor":"Dr Carter",
                            "start":"2027-01-06T09:00:00"}
                            """.formatted(patient);
                    var request = HttpRequest.newBuilder()
                            .uri(URI.create("http://localhost:8080/visits"))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(body))
                            .build();
                    var response = client.send(request,
                            HttpResponse.BodyHandlers.discarding());
                    counts.merge(response.statusCode(), 1, Integer::sum);
                    return null;
                }));
            }
            start.countDown();
            for (var task : tasks) {
                task.get();
            }
        }
        System.out.println(counts);
    }
}
