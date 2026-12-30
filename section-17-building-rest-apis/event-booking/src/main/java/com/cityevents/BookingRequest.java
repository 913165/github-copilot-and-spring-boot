package com.cityevents;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record BookingRequest(
        @NotBlank(message = "Please enter your name.")
        String name,
        @Min(value = 1, message = "Book at least one place.")
        @Max(value = 6, message = "Book at most six places.")
        int places) {
}
