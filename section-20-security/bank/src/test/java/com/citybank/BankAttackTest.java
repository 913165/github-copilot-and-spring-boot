package com.citybank;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet
    .request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet
    .request.SecurityMockMvcRequestPostProcessors.jwt;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
class BankAttackTest {
    @Autowired MockMvcTester mvc;
    @Autowired JdbcTemplate db;

    @BeforeEach
    void setUp() {
        db.update("delete from account");
        db.update(
            "insert into account (id, owner, balance) values (?, ?, ?)",
            1, "victor", 5000
        );
        db.update(
            "insert into account (id, owner, balance) values (?, ?, ?)",
            2, "claire", 800
        );
    }

    int transfer(String user, String role, int from, int to, int amount) {
        String body = """
            {"fromId":%d,"toId":%d,"amount":%d}
            """.formatted(from, to, amount);
        return mvc.post().uri("/transfers")
            .with(csrf())
            .with(jwt().jwt(j -> j.subject(user))
                .authorities(new SimpleGrantedAuthority("ROLE_" + role)))
            .contentType(MediaType.APPLICATION_JSON)
            .content(body)
            .exchange().getResponse().getStatus();
    }

    @Test
    void cannotTransferFromAnotherCustomer() {
        assertEquals(404, transfer("victor", "CUSTOMER", 2, 1, 100));
    }

    @Test
    void simultaneousTransfersCannotOverdraw() throws Exception {
        var ready = new CountDownLatch(10);
        var start = new CountDownLatch(1);
        List<Future<Integer>> results = new ArrayList<>();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10; i++) {
                results.add(executor.submit(() -> {
                    ready.countDown();
                    start.await();
                    return transfer("victor", "CUSTOMER", 1, 2, 1000);
                }));
            }
            try {
                assertTrue(ready.await(10, SECONDS));
            } finally {
                start.countDown();
            }
            int success = 0;
            int conflict = 0;
            for (var result : results) {
                int status = result.get(30, SECONDS);
                if (status == 204) success++;
                if (status == 409) conflict++;
            }
            assertEquals(5, success);
            assertEquals(5, conflict);
        }
        assertEquals(0, db.queryForObject(
            "select balance from account where id = 1", Integer.class
        ));
    }

    @Test
    void tellerCannotTransfer() {
        assertEquals(403, transfer("teller", "TELLER", 1, 2, 100));
    }

    @Test
    void cannotTransferMoreThanBalance() {
        assertEquals(409, transfer("victor", "CUSTOMER", 1, 2, 5001));
    }

    @Test
    void rejectsInvalidAmounts() {
        for (int amount : new int[] {0, -100, 50001}) {
            assertEquals(400, transfer("victor", "CUSTOMER", 1, 2, amount));
        }
    }

    @Test
    void noTokenIsUnauthorized() {
        assertEquals(401, mvc.get().uri("/accounts/1")
            .exchange().getResponse().getStatus());
    }

    @Test
    void cannotReadAnotherCustomerAccount() {
        int status = mvc.get().uri("/accounts/2")
            .with(jwt().jwt(j -> j.subject("victor"))
                .authorities(new SimpleGrantedAuthority("ROLE_CUSTOMER")))
            .exchange().getResponse().getStatus();
        assertEquals(404, status);
    }
}
