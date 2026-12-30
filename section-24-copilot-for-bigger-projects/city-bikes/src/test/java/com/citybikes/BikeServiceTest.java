package com.citybikes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class BikeServiceTest {

    @Mock
    private BikeRepository bikeRepository;

    private BikeService bikeService;

    @BeforeEach
    void setUp() {
        bikeService = new BikeService(bikeRepository);
    }

    @Test
    void returnsFreeBikesCheapestFirst() {
        Bike cheapestBike = new Bike("City bike", 5);
        Bike moreExpensiveBike = new Bike("Touring bike", 12);
        when(bikeRepository.findByFreeTrueOrderByPricePerHourAsc())
                .thenReturn(List.of(cheapestBike, moreExpensiveBike));

        List<BikeView> result = bikeService.findFreeBikes();

        assertEquals(
                List.of(BikeView.of(cheapestBike), BikeView.of(moreExpensiveBike)),
                result);
        verify(bikeRepository).findByFreeTrueOrderByPricePerHourAsc();
    }

    @Test
    void returnsAnEmptyListWhenNoBikesAreFree() {
        when(bikeRepository.findByFreeTrueOrderByPricePerHourAsc()).thenReturn(List.of());

        List<BikeView> result = bikeService.findFreeBikes();

        assertEquals(List.of(), result);
        verify(bikeRepository).findByFreeTrueOrderByPricePerHourAsc();
    }
}
