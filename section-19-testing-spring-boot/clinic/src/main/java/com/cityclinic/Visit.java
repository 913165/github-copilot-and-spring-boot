package com.cityclinic;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Visit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patient;

    @Column(nullable = false)
    private String doctor;

    @Column(name = "start_time", nullable = false)
    private LocalDateTime start;

    public Visit() {
    }

    public Visit(String patient, String doctor, LocalDateTime start) {
        this.patient = patient;
        this.doctor = doctor;
        this.start = start;
    }

    public Long getId() {
        return id;
    }

    public String getPatient() {
        return patient;
    }

    public String getDoctor() {
        return doctor;
    }

    public LocalDateTime getStart() {
        return start;
    }
}
