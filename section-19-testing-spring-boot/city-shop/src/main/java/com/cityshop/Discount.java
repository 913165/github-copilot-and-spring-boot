package com.cityshop;

public class Discount {
    public int of(int total, String code) {
        if (!"SAVE10".equals(code) || total < 1000) {
            return 0;
        }

        int discount = total * 10 / 100;
        return Math.min(discount, 500);
    }
}
