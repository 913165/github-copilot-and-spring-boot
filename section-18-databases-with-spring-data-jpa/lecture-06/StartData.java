package com.cityshop;

import java.util.List;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class StartData implements ApplicationRunner {
    private final CustomerRepository customers;

    public StartData(CustomerRepository customers) {
        this.customers = customers;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (customers.count() == 0) {
            Customer priya = new Customer("Priya");
            priya.addOrder(new ShopOrder("Lamp", 1200));
            priya.addOrder(new ShopOrder("Chair", 3400));
            Customer oscar = new Customer("Oscar");
            oscar.addOrder(new ShopOrder("Mug", 250));
            customers.saveAll(List.of(priya, oscar));
        }
    }
}
