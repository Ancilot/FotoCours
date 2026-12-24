package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.PriceLocation;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceLocationRepository extends JpaRepository<PriceLocation, Integer> {
    Optional<PriceLocation> findFirstByLocationPriceAndDatePriceLessThanEqualOrderByDatePriceDescIdPriceDesc(
            Integer locationPrice,
            LocalDate datePrice
    );
    List<PriceLocation> findByLocationPriceOrderByDatePriceDesc(Integer locationPrice);
}