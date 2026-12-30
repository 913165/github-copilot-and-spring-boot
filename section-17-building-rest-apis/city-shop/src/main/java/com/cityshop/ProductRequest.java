package com.cityshop;

import jakarta.validation.constraints.*;

public record ProductRequest(
        @NotBlank(message = "Please enter a name.")
        @Size(max = 40, message = "Use at most 40 characters.")
        String name,
        @Min(value = 1, message = "Price must be at least 1.")
        @Max(value = 100000, message = "Price must be at most 100000.")
        int price,
        @Min(value = 0, message = "Purchase price cannot be negative.")
        int purchasePrice) {
}
