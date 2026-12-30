package com.cityshop;

public record NewOrder(String customer, String email,
        String product, int pieces) {
}
