package com.cityshop;

import io.swagger.v3.oas.annotations.media.Schema;

public record NewOrder(
        @Schema(example = "Alex Smith") String customer,
        @Schema(example = "alex@example.com") String email,
        @Schema(example = "Lamp") String product,
        @Schema(example = "2") int pieces) {
}
