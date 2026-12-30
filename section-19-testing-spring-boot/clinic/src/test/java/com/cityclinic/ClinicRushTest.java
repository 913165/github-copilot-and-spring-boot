package com.cityclinic;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class ClinicRushTest {
    @Value("${local.server.port}")
    private int port;

    @Test
    void onlyOnePatientBooksTheSameTime() throws Exception {
        var client = HttpClient.newHttpClient();
        var ready = new CountDownLatch(50);
        var start = new CountDownLatch(1);
        var futures = new ArrayList<Future<Integer>>();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 50; i++) {
                int patient = i;
                futures.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();

                    var body = """
                            {"patient":"Pat%d","doctor":"Dr Lee",
                            "start":"2099-01-01T10:00:00"}
                            """.formatted(patient);
                    var request = HttpRequest.newBuilder()
                            .uri(URI.create(
                                    "http://localhost:" + port + "/visits"))
                            .header("Content-Type", "application/json")
                            .POST(HttpRequest.BodyPublishers.ofString(body))
                            .build();
                    var response = client.send(
                            request,
                            HttpResponse.BodyHandlers.discarding());
                    return response.statusCode();
                }));
            }

            ready.await();
            start.countDown();

            var created = 0;
            var conflicts = 0;
            for (var future : futures) {
                var status = future.get();
                if (status == 201) {
                    created++;
                } else if (status == 409) {
                    conflicts++;
                }
            }

            assertThat(created).isEqualTo(1);
            assertThat(conflicts).isEqualTo(49);
        }
    }
}
