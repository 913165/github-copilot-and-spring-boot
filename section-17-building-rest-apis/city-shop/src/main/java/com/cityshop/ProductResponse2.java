package com.cityshop;

public record ProductResponse2(int id, String name, Money price) {
    public static ProductResponse2 from(Product product) {
        return new ProductResponse2(product.id(), product.name(),
                new Money(product.price(), "INR"));
    }
}
