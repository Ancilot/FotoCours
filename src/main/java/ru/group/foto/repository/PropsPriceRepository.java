package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.PropsPrice;

import java.util.List;
import java.util.Optional;

public interface PropsPriceRepository extends JpaRepository<PropsPrice, Integer> {
    List<PropsPrice> findByPropsOrderByDatePriceDesc(Integer props);
}

