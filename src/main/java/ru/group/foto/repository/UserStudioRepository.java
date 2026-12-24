package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.UserStudio;

import java.util.Optional;

public interface UserStudioRepository extends JpaRepository<UserStudio, Integer> {
    Optional<UserStudio> findByEmailIgnoreCase(String email);
    Optional<UserStudio> findByPfoneNumber(String pfoneNumber);

    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdUserNot(String email, Integer idUser);

    boolean existsByPfoneNumber(String pfoneNumber);
    boolean existsByPfoneNumberAndIdUserNot(String pfoneNumber, Integer idUser);
}