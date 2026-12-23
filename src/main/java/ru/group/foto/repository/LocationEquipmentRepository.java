package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.LocationEquipment;

import java.util.List;
import java.util.Optional;

public interface LocationEquipmentRepository extends JpaRepository<LocationEquipment, Integer> {
    List<LocationEquipment> findByLocationEq(Integer locationEq);
    List<LocationEquipment> findByEquipment(Integer equipment);
}

