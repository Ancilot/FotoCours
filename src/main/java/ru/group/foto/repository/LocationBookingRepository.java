package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.LocationBooking;

import java.util.List;
import java.util.Optional;

public interface LocationBookingRepository extends JpaRepository<LocationBooking, Integer> {
    List<LocationBooking> findByStatus(String status);
    List<LocationBooking> findByTopic(Integer topic);
}

