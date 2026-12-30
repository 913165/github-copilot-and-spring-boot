package com.cityshop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class DeliveryFeeTest {
    @ParameterizedTest
    @CsvSource({
        "1999, false, 80",
        "1999, true, 230",
        "2000, false, 0",
        "2000, true, 150",
        "2001, false, 0",
        "2001, true, 150"
    })
    void calculatesDeliveryFee(int price, boolean express, int fee) {
        assertThat(new DeliveryFee().of(price, express)).isEqualTo(fee);
    }
}
