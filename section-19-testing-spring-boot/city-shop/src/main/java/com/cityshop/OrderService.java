package com.cityshop;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final ProductRepository productRepository;
    private final OrderMail orderMail;

    public OrderService(
            ProductRepository productRepository,
            OrderMail orderMail) {
        this.productRepository = productRepository;
        this.orderMail = orderMail;
    }

    public void order(int productId, int amount, String email) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found: " + productId));

        product.take(amount);
        productRepository.save(product);
        orderMail.send(email, amount + " x " + product.getName());
    }
}
