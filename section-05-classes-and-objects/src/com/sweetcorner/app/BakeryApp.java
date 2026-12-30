package com.sweetcorner.app;

import com.sweetcorner.model.Cake;
import com.sweetcorner.service.BillService;

public class BakeryApp {
    public static void main(String[] args) {
        BillService billService = new BillService();

        Cake vanillaCake = new Cake("Vanilla Cake", 500);
        Cake chocolateCake = new Cake("Chocolate Cake", 600);

        System.out.println("Nora: " + billService.total(vanillaCake, 2) + " rupees");
        System.out.println("Thomas: " + billService.total(chocolateCake, 3) + " rupees");
    }
}
