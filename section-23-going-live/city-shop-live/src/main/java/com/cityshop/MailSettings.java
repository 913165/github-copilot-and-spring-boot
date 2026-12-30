package com.cityshop;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "shop.mail")
public record MailSettings(
        @NotBlank String host,
        @NotBlank String key,
        @Min(1) @Max(1000) int maxPerHour) {
}
