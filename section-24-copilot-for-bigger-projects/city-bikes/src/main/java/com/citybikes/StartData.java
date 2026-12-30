package com.citybikes;

import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartData implements CommandLineRunner {

    private final BikeRepository bikes;

    public StartData(BikeRepository bikes) {
        this.bikes = bikes;
    }

    @Override
    public void run(String... args) {
        bikes.saveAll(List.of(new Bike("City Bike", 40),
                new Bike("Mountain Bike", 90), new Bike("Cargo Bike", 120)));
    }
}
