package com.citybikes;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record NewRental(@NotNull Long bikeId, @NotBlank String customer) {
}
