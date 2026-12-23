package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.Photographer;

import java.util.List;
import java.util.Optional;

public interface PhotographerRepository extends JpaRepository<Photographer, Integer> {
    List<Photographer> findByStatus(String status);
}

