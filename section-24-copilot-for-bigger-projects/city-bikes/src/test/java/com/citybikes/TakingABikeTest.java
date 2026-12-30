package com.citybikes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class TakingABikeTest {

    @Mock
    private BikeRepository bikeRepository;

    private BikeService bikeService;

    @BeforeEach
    void setUp() {
        bikeService = new BikeService(bikeRepository);
    }

    @Test
    void takingAFreeBikeReturnsItsViewAndMarksItUnavailable() {
        Bike bike = new Bike("City bike", 12);
        when(bikeRepository.findById(42L)).thenReturn(Optional.of(bike));

        BikeView result = bikeService.takeBike(42L);

        assertEquals(new BikeView(null, "City bike", 12), result);
        assertFalse(bike.isFree());
    }

    @Test
    void takingAMissingBikeThrowsNotFoundException() {
        when(bikeRepository.findById(42L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> bikeService.takeBike(42L));
    }

    @Test
    void takingAnUnavailableBikeThrowsBikeNotFreeException() {
        Bike bike = new Bike("City bike", 12);
        bike.take();
        when(bikeRepository.findById(42L)).thenReturn(Optional.of(bike));

        assertThrows(BikeNotFreeException.class, () -> bikeService.takeBike(42L));
        assertFalse(bike.isFree());
    }
}
