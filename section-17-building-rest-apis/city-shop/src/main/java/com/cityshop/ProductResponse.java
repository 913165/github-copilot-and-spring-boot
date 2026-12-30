package com.cityshop;

public record ProductResponse(int id, String name, int price) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.id(), product.name(), product.price());
    }
}
