package com.cityshop;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {
    private final CustomerRepository customers;

    public CustomerController(CustomerRepository customers) {
        this.customers = customers;
    }

    @GetMapping("/customers")
    @Transactional(readOnly = true)
    public List<CustomerResponse> all() {
        return customers.findAllWithOrders().stream()
                .map(CustomerResponse::from)
                .toList();
    }
}
