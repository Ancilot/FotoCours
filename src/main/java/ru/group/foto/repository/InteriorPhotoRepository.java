package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.InteriorPhoto;

import java.util.List;
import java.util.Optional;

public interface InteriorPhotoRepository extends JpaRepository<InteriorPhoto, Integer> {
    List<InteriorPhoto> findByLocationBooking(Integer locationBooking);
}

