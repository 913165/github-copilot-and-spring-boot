package com.cityshop;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record Tracking(
        @JsonProperty("parcel_no") String parcelNo,
        Status status,
        LocalDate eta,
        @JsonProperty("weight_kg") BigDecimal weightKg,
        List<Stop> stops) {

    public record Stop(String city, LocalDateTime at) {}

    public enum Status {
        ON_THE_WAY, UNKNOWN;

        @JsonCreator
        public static Status from(String value) {
            return "ON_THE_WAY".equals(value) ? ON_THE_WAY : UNKNOWN;
        }
    }
}
