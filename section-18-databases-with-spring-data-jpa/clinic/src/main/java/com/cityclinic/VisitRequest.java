package com.cityclinic;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record VisitRequest(
        @NotBlank(message = "Patient is required")
        @Size(max = 255, message = "Patient is too long")
        String patient,
        @NotBlank(message = "Doctor is required")
        @Size(max = 255, message = "Doctor is too long")
        String doctor,
        @NotNull(message = "Start is required")
        @Future(message = "Start must be in the future")
        LocalDateTime start) {
}
