package com.cityshop;

import java.util.List;
import java.util.Map;

public class OldShop {
    public static class PriceList {
        private final Map<String, Integer> prices =
                Map.of("Lamp", 1200, "Chair", 3400);
        public int price(String name) {
            return prices.get(name);
        }
    }
    public static class CartService {
        private final PriceList prices;
        public CartService(PriceList prices) {
            this.prices = prices;
        }
        public int total(List<String> names) {
            return names.stream().mapToInt(prices::price).sum();
        }
    }
    public static class CartPrinter {
        private final CartService cart;
        public CartPrinter(CartService cart) {
            this.cart = cart;
        }
        public void print(List<String> names) {
            System.out.println(cart.total(names));
        }
    }
    public static void main(String[] args) {
        PriceList prices = new PriceList();
        CartService cart = new CartService(prices);
        CartPrinter printer = new CartPrinter(cart);
        printer.print(List.of("Lamp", "Chair"));
    }
}
