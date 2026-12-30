package com.sweetcorner.service;

import com.sweetcorner.model.Cake;

public class BillService {
    public int total(Cake cake, int count) {
        int total = cake.price() * count;

        if (count >= 3) {
            total = total * 90 / 100;
        }

        return total + 50;
    }
}
