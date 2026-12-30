package com.cityshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class CityShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(CityShopApplication.class, args);
    }
}
