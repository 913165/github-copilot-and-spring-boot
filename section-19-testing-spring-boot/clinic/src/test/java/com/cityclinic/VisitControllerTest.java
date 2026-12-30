package com.cityclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verifyNoInteractions;

@WebMvcTest(VisitController.class)
class VisitControllerTest {
    @Autowired
    private MockMvcTester mvc;

    @MockitoBean
    private VisitService visits;

    @Test
    void takenTimeReturnsConflict() {
        doThrow(new VisitTakenException("Time taken"))
                .when(visits).book(any(VisitRequest.class));

        var result = mvc.post()
                .uri("/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"patient":"Pat","doctor":"Dr Lee",
                        "start":"2099-01-01T10:00:00"}
                        """)
                .exchange();

        assertThat(result).hasStatus(HttpStatus.CONFLICT);
    }

    @Test
    void pastTimeReturnsValidationError() {
        var result = mvc.post()
                .uri("/visits")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"patient":"Pat","doctor":"Dr Lee",
                        "start":"2000-01-01T10:00:00"}
                        """)
                .exchange();

        assertThat(result).hasStatus(HttpStatus.BAD_REQUEST);
        assertThat(result).bodyJson()
                .extractingPath("$.errors.start")
                .isNotNull();
        verifyNoInteractions(visits);
    }
}
