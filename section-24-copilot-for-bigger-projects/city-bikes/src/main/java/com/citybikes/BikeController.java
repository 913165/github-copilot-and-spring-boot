package com.citybikes;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bikes")
public class BikeController {

    private final BikeService bikeService;

    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @GetMapping("/free")
    public List<BikeView> findFreeBikes() {
        return bikeService.findFreeBikes();
    }

    @PostMapping("/{id}/take")
    public BikeView takeBike(@PathVariable Long id) {
        return bikeService.takeBike(id);
    }
}
