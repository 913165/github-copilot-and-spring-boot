package com.cityshop;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

class DiscountTest {
    @Test
    void save10At2000Gives200() {
        assertThat(new Discount().of(2000, "SAVE10")).isEqualTo(200);
    }

    @Test
    void wrongCodeGives0() {
        assertThat(new Discount().of(2000, "WRONG")).isZero();
    }

    @Test
    void belowLimitGives0() {
        assertThat(new Discount().of(999, "SAVE10")).isZero();
    }

    @Test
    void exactLimitGives100() {
        assertThat(new Discount().of(1000, "SAVE10")).isEqualTo(100);
    }

    @Test
    void discountIsCappedAt500() {
        assertThat(new Discount().of(10000, "SAVE10")).isEqualTo(500);
    }

    @Test
    void save10UsesExactPercentage() {
        assertThat(new Discount().of(1999, "SAVE10")).isEqualTo(199);
    }
}
