package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.UserStudio;

import java.util.Optional;

public interface UserStudioRepository extends JpaRepository<UserStudio, Integer> {
    Optional<UserStudio> findByEmailIgnoreCase(String email);
    Optional<UserStudio> findByPfoneNumber(String pfoneNumber);
}