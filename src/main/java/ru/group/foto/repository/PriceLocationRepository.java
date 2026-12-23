package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.PriceLocation;

import java.util.List;
import java.util.Optional;

public interface PriceLocationRepository extends JpaRepository<PriceLocation, Integer> {
    List<PriceLocation> findByLocationPriceOrderByDatePriceDesc(Integer locationPrice);
}

