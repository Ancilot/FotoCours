package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByClient(Integer client);
    List<Booking> findByPhotographer(Integer photographer);
    List<Booking> findByStateB(String stateB);
}

