package com.pethotel;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record NewBooking(
    @NotNull Long roomId,
    @NotNull Species species,
    @NotBlank @Size(max = 200) String petName,
    @NotNull LocalDate checkIn,
    @NotNull LocalDate checkOut
) {
}
