package com.cityshop;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReminderService {
    private final MessageSender sender;

    public ReminderService(MessageSender sender) {
        this.sender = sender;
    }

    public int remind(List<Customer> customers) {
        for (Customer customer : customers) {
            String text = "Hello " + customer.name()
                    + ", your order is ready.";
            sender.send(customer.phone(), text);
        }
        return customers.size();
    }
}
