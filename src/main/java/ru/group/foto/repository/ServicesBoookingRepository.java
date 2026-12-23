package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.ServicesBoooking;

import java.util.List;

public interface ServicesBoookingRepository extends JpaRepository<ServicesBoooking, Integer> {
    List<ServicesBoooking> findByBoooking(Integer boooking);
    List<ServicesBoooking> findByServices(Integer services);
}

