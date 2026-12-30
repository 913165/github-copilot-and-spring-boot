package com.cityclinic;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class VisitServiceTest {
    private final VisitRepository visits = Mockito.mock(
            VisitRepository.class);
    private final VisitService service = new VisitService(visits);

    @Test
    void savesFreeTime() {
        var request = new VisitRequest(
                "Pat", "Dr Lee", LocalDateTime.now().plusDays(1));
        var saved = new Visit(
                "Pat", "Dr Lee", request.start());

        when(visits.saveAndFlush(any(Visit.class))).thenReturn(saved);

        assertThat(service.book(request)).isSameAs(saved);
        verify(visits).saveAndFlush(any(Visit.class));
    }

    @Test
    void rejectsTakenTime() {
        var request = new VisitRequest(
                "Pat", "Dr Lee", LocalDateTime.now().plusDays(1));

        when(visits.saveAndFlush(any(Visit.class)))
                .thenThrow(new DataIntegrityViolationException("taken"));

        assertThatThrownBy(() -> service.book(request))
                .isInstanceOf(VisitTakenException.class);
    }
}
