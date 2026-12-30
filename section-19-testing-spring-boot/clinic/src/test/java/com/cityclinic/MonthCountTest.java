package com.cityclinic;

import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
class MonthCountTest {
    @Container
    @ServiceConnection
    static final PostgreSQLContainer postgres =
            new PostgreSQLContainer("postgres:16");

    @Autowired
    private VisitRepository repository;

    @Test
    void countsVisitsByMonth() {
        repository.saveAll(List.of(
                new Visit("Ava", "Lee",
                        LocalDateTime.of(2027, 1, 5, 9, 0)),
                new Visit("Noah", "Kim",
                        LocalDateTime.of(2027, 1, 20, 9, 0)),
                new Visit("Mia", "Patel",
                        LocalDateTime.of(2027, 2, 8, 9, 0))
        ));

        var counts = repository.countByMonth();

        assertThat(counts).hasSize(2);
        assertThat(counts.get(0).getPeriod()).isEqualTo("2027-01");
        assertThat(counts.get(0).getVisits()).isEqualTo(2);
        assertThat(counts.get(1).getPeriod()).isEqualTo("2027-02");
        assertThat(counts.get(1).getVisits()).isEqualTo(1);
    }
}
