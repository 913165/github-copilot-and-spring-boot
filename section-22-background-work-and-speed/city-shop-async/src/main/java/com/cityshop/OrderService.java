package com.cityshop;

import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final StockService stockService;
    private final InvoiceService invoiceService;
    private final MailService mailService;
    private final AtomicInteger nextNumber = new AtomicInteger();

    public OrderService(StockService stockService,
            InvoiceService invoiceService, MailService mailService) {
        this.stockService = stockService;
        this.invoiceService = invoiceService;
        this.mailService = mailService;
    }

    public Order place(NewOrder request) throws InterruptedException {
        Order order = new Order(nextNumber.incrementAndGet(),
                request.customer(), request.product());
        stockService.reserve(order);
        invoiceService.create(order);
        mailService.send(order);
        return order;
    }
}
