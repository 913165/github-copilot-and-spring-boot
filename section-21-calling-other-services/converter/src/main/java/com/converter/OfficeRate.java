package com.converter;

import java.math.BigDecimal;
import java.time.LocalDate;

public record OfficeRate(
        String currency, BigDecimal rupees, LocalDate day) {
}
