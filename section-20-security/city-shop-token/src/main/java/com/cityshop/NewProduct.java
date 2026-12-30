package com.cityshop;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record NewProduct(
        @NotBlank(message = "Name is required") String name,
        @Positive(message = "Price must be positive") int price) {
}
