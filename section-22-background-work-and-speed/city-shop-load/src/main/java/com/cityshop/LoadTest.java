package com.cityshop;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class LoadTest {

    record Result(int status, long nanos) {
    }

    public static void main(String[] args) throws Exception {
        int n = args.length > 0 ? Integer.parseInt(args[0]) : 1000;
        URI address = URI.create(args.length > 1 ? args[1]
                : "http://localhost:8080/invoice");
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1).build();
        HttpRequest request = HttpRequest.newBuilder(address).build();
        CountDownLatch start = new CountDownLatch(1);
        List<Future<Result>> results = new ArrayList<>();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < n; i++) {
                results.add(executor.submit(() -> {
                    start.await();
                    long began = System.nanoTime();
                    int status = client.send(request, HttpResponse
                            .BodyHandlers.discarding()).statusCode();
                    return new Result(status, System.nanoTime() - began);
                }));
            }
            long began = System.nanoTime();
            start.countDown();
            int ok = 0;
            long slowest = 0;
            for (Future<Result> future : results) {
                Result result = future.get();
                ok += result.status() == 200 ? 1 : 0;
                slowest = Math.max(slowest, result.nanos());
            }
            System.out.printf("200: %d, other: %d%n", ok, n - ok);
            System.out.printf("slowest answer: %.1f s%n", slowest / 1e9);
            System.out.printf("whole time: %.1f s%n",
                    (System.nanoTime() - began) / 1e9);
        }
    }
}
