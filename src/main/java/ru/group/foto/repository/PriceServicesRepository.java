package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.PriceServices;

import java.util.List;
import java.util.Optional;

public interface PriceServicesRepository extends JpaRepository<PriceServices, Integer> {
    List<PriceServices> findByServicesOrderByDatePriceDesc(Integer services);
}

