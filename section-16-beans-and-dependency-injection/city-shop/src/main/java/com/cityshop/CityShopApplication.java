package com.cityshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class CityShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(CityShopApplication.class, args);
    }
}
