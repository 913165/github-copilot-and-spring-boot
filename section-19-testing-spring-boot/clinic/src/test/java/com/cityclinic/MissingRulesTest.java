package com.cityclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class MissingRulesTest {
    @Autowired
    private VisitService visits;

    @Autowired
    private MockMvcTester mvc;

    @Test
    void emptyPatientIsRejected() {
        var start = LocalDateTime.now().plusDays(2).withNano(0);
        var result = mvc.post()
                .uri("/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"patient":"","doctor":"Dr Empty","start":"%s"}
                        """.formatted(start))
                .exchange();

        assertThat(result).hasStatus(HttpStatus.BAD_REQUEST);
        assertThat(result).bodyJson()
                .extractingPath("$.errors.patient")
                .isNotNull();
    }

    @Test
    void cancelledTimeCanBeBookedAgain() {
        var start = LocalDate.now().plusDays(2).atTime(10, 0);
        var first = visits.book(
                new VisitRequest("Pat", "Dr Cancel", start));

        visits.cancel(first.getId());

        var replacement = visits.book(
                new VisitRequest("Sam", "Dr Cancel", start));

        assertThat(visits.day("Dr Cancel", start.toLocalDate()))
                .extracting(Visit::getId)
                .containsExactly(replacement.getId());
    }

    @Test
    void dayIsSortedByTime() {
        var date = LocalDate.now().plusDays(2);
        var early = date.atTime(9, 0);
        var late = date.atTime(15, 0);

        visits.book(new VisitRequest("Pat", "Dr Sort", late));
        visits.book(new VisitRequest("Sam", "Dr Sort", early));

        assertThat(visits.day("Dr Sort", date))
                .extracting(Visit::getStart)
                .containsExactly(early, late);
    }
}
