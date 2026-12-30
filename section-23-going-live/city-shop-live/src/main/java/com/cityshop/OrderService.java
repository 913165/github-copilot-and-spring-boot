package com.cityshop;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger log =
            LoggerFactory.getLogger(OrderService.class);

    private final JdbcClient jdbc;

    public OrderService(JdbcClient jdbc, MailSettings mail) {
        this.jdbc = jdbc;
        log.info("Mails go to {}, at most {} per hour",
                mail.host(), mail.maxPerHour());
    }

    public Order place(NewOrder order) {
        int number = jdbc.sql("""
                SELECT COALESCE(MAX(number), 0) + 1 FROM shop_order
                """).query(Integer.class).single();
        jdbc.sql("INSERT INTO shop_order VALUES (?, ?, ?)")
                .params(number, order.product(), order.pieces()).update();
        log.info("New order placed: {}", number);
        return new Order(number, order.product(), order.pieces());
    }

    public List<Order> all() {
        return jdbc.sql("SELECT * FROM shop_order ORDER BY number")
                .query(Order.class).list();
    }
}
