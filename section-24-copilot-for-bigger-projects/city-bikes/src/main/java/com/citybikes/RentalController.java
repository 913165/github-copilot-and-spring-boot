package com.citybikes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentalView start(@Valid @RequestBody NewRental order) {
        return rentalService.start(order);
    }

    @PostMapping("/{id}/end")
    public RentalView end(@PathVariable("id") Long id) {
        return rentalService.end(id);
    }

    @PostMapping("/{id}/discount")
    public RentalView discount(@PathVariable Long id,
            @RequestParam int percent) {
        return rentalService.discount(id, percent);
    }
}
