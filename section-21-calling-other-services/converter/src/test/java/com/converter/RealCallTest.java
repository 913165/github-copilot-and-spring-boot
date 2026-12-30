package com.converter;

import static org.junit.jupiter.api.Assertions.*;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_CLASS)
class RealCallTest {
    private static final ExecutorService EXECUTOR =
            Executors.newCachedThreadPool();
    private static final HttpServer SERVER = startServer();

    @Autowired
    private RateService service;

    @DynamicPropertySource
    static void properties(DynamicPropertyRegistry registry) {
        registry.add("spring.http.serviceclient.office.base-url",
                () -> "http://127.0.0.1:" + SERVER.getAddress().getPort());
    }

    @AfterAll
    static void stopServer() {
        SERVER.stop(0);
        EXECUTOR.shutdownNow();
    }

    @Test
    void readsJson() {
        var rate = service.rate("EUR").rate();

        assertEquals("EUR", rate.currency());
        assertEquals(new BigDecimal("104.35"), rate.rupees());
        assertEquals(LocalDate.parse("2027-01-08"), rate.day());
    }

    @Test
    void slowResponseTimesOut() {
        assertTimeoutPreemptively(Duration.ofSeconds(3), () -> {
            var e = assertThrows(
                    RateService.NoRate.class, () -> service.rate("USD"));
            assertEquals("No rate for USD at the moment", e.getMessage());
        });
    }

    @Test
    void unavailableReturnsNoRate() {
        var e = assertThrows(
                RateService.NoRate.class, () -> service.rate("GBP"));
        assertEquals("No rate for GBP at the moment", e.getMessage());
    }

    private static HttpServer startServer() {
        try {
            var server = HttpServer.create(
                    new InetSocketAddress("127.0.0.1", 0), 0);
            server.createContext("/rates/", RealCallTest::respond);
            server.setExecutor(EXECUTOR);
            server.start();
            return server;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static void respond(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if (path.equals("/rates/USD")) {
            try {
                TimeUnit.SECONDS.sleep(4);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                exchange.close();
                return;
            }
        }
        if (path.equals("/rates/GBP")) {
            exchange.sendResponseHeaders(503, -1);
            exchange.close();
            return;
        }
        String json = """
                {"currency":"EUR","rupees":104.35,"day":"2027-01-08"}
                """;
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.sendResponseHeaders(200, body.length);
        try (var out = exchange.getResponseBody()) {
            out.write(body);
        }
    }
}
