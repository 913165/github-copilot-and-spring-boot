package com.citybikes;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BikeRepository extends JpaRepository<Bike, Long> {

    List<Bike> findByFreeTrueOrderByPricePerHourAsc();
}
