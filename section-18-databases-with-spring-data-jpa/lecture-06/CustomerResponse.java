package com.cityshop;

import java.util.List;

public record CustomerResponse(
        Integer id, String name, List<OrderLine> orders) {
    public static CustomerResponse from(Customer customer) {
        List<OrderLine> orders = customer.getOrders().stream()
                .map(order -> new OrderLine(
                        order.getItem(), order.getPrice()))
                .toList();
        return new CustomerResponse(
                customer.getId(), customer.getName(), orders);
    }
}
