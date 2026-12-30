package com.citybank;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record TransferRequest(
    @NotNull Long fromId,
    @NotNull Long toId,
    @NotNull @Min(1) @Max(50000) Integer amount
) {}
