package com.cityshop;

import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class ProductFacts {

    @Async
    public CompletableFuture<Integer> price(int id) throws InterruptedException {
        Thread.sleep(1_000);
        Show.line("price is here");
        return CompletableFuture.completedFuture(900);
    }

    @Async
    public CompletableFuture<Integer> stock(int id) throws InterruptedException {
        Thread.sleep(2_000);
        Show.line("stock is here");
        return CompletableFuture.completedFuture(7);
    }

    @Async
    public CompletableFuture<Double> stars(int id) throws InterruptedException {
        Thread.sleep(1_500);
        Show.line("stars are here");
        return CompletableFuture.completedFuture(4.6);
    }
}
