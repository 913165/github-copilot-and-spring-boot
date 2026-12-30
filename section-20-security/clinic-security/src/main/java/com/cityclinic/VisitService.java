package com.cityclinic;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class VisitService {
    private final VisitRepository visits;

    public VisitService(VisitRepository visits) {
        this.visits = visits;
    }

    public Visit book(VisitRequest request) {
        Visit visit = new Visit(
                request.patient(), request.doctor(), request.start());
        try {
            return visits.saveAndFlush(visit);
        } catch (DataIntegrityViolationException exception) {
            throw new VisitTakenException(
                    "This doctor already has a visit at this time");
        }
    }

    public List<Visit> day(String doctor, LocalDate date) {
        LocalDateTime from = date.atStartOfDay();
        LocalDateTime to = date.plusDays(1).atStartOfDay();
        return visits.findForDoctor(doctor, from, to);
    }

    public void cancel(Long id) {
        visits.deleteById(id);
    }
}
