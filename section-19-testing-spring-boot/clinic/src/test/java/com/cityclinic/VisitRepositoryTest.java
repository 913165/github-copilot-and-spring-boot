package com.cityclinic;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
class VisitRepositoryTest {
    @Autowired
    private VisitRepository visits;

    @Test
    void sameDoctorCannotBookSameTime() {
        var start = LocalDateTime.now().plusDays(1);
        visits.saveAndFlush(new Visit("Pat", "Dr Lee", start));

        assertThatThrownBy(() ->
                visits.saveAndFlush(new Visit("Sam", "Dr Lee", start)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }

    @Test
    void differentDoctorsCanBookSameTime() {
        var start = LocalDateTime.now().plusDays(1);

        visits.saveAndFlush(new Visit("Pat", "Dr Lee", start));
        visits.saveAndFlush(new Visit("Sam", "Dr Kim", start));

        assertThat(visits.count()).isEqualTo(2);
    }
}
