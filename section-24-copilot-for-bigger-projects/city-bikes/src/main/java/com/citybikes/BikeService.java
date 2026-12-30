package com.citybikes;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BikeService {

    private final BikeRepository bikeRepository;

    public BikeService(BikeRepository bikeRepository) {
        this.bikeRepository = bikeRepository;
    }

    public List<BikeView> findFreeBikes() {
        return bikeRepository.findByFreeTrueOrderByPricePerHourAsc()
                .stream()
                .map(BikeView::of)
                .toList();
    }

    @Transactional
    public BikeView takeBike(Long id) {
        Bike bike = bikeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bike", id));
        bike.take();
        return BikeView.of(bike);
    }
}
