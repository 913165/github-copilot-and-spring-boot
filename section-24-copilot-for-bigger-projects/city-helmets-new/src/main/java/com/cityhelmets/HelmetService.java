package com.cityhelmets;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class HelmetService {

    public List<Helmet> all() {
        return List.of(
                new Helmet("Road", "M", 30, LocalDate.of(2026, 11, 3)),
                new Helmet("Kids", "S", 20, LocalDate.of(2026, 12, 1)));
    }
}
