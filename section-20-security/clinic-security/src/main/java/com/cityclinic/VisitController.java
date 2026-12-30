package com.cityclinic;

import jakarta.validation.Valid;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class VisitController {
    private final VisitService visits;

    public VisitController(VisitService visits) {
        this.visits = visits;
    }

    @PostMapping("/visits")
    @PreAuthorize("hasRole('RECEPTION')")
    public ResponseEntity<Visit> book(
            @Valid @RequestBody VisitRequest request) {
        Visit visit = visits.book(request);
        URI location = URI.create("/visits/" + visit.getId());
        return ResponseEntity.created(location).body(visit);
    }

    @GetMapping("/visits")
    @PreAuthorize("hasRole('RECEPTION') or "
            + "(hasRole('DOCTOR') and #doctor == authentication.name)")
    public List<Visit> day(@RequestParam("doctor") String doctor,
            @RequestParam("date") LocalDate date) {
        return visits.day(doctor, date);
    }

    @DeleteMapping("/visits/{id}")
    @PreAuthorize("hasRole('RECEPTION')")
    public ResponseEntity<Void> cancel(@PathVariable("id") Long id) {
        visits.cancel(id);
        return ResponseEntity.noContent().build();
    }
}
