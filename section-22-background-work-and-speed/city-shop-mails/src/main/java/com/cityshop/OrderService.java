package com.cityshop;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final ShopOrderRepository orders;
    private final OrderMailRepository mails;

    public OrderService(ShopOrderRepository orders,
            OrderMailRepository mails) {
        this.orders = orders;
        this.mails = mails;
    }

    @Transactional
    public ShopOrder place(NewOrder request) {
        ShopOrder order = orders.save(new ShopOrder(request.customer(),
                request.email(), request.product()));
        mails.save(new OrderMail(order.getId(), order.getEmail(),
                "Hello " + order.getCustomer() + ", thank you for your "
                        + order.getProduct()));
        return order;
    }
}
