package com.cityshop;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReminderController {
    private final ReminderService reminders;

    public ReminderController(ReminderService reminders) {
        this.reminders = reminders;
    }

    @GetMapping("/remind")
    public String remind() {
        List<Customer> customers = List.of(
                new Customer("Anita", "00000 11111"),
                new Customer("Thomas", "00000 22222"));
        return reminders.remind(customers) + " messages sent";
    }
}
