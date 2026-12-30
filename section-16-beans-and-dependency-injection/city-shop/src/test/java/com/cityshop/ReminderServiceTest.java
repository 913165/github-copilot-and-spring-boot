package com.cityshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

public class ReminderServiceTest {
    @Test
    public void sendsReminders() {
        List<String> texts = new ArrayList<>();
        MessageSender sender = (phone, text) -> texts.add(text);
        ReminderService service = new ReminderService(sender);
        List<Customer> customers = List.of(
                new Customer("Anita", "00000 11111"),
                new Customer("Thomas", "00000 22222"));

        assertEquals(2, service.remind(customers));
        assertEquals("Hello Anita, your order is ready.", texts.get(0));
    }
}
