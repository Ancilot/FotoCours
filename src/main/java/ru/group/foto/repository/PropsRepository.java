package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.Props;

import java.util.List;
import java.util.Optional;

public interface PropsRepository extends JpaRepository<Props, Integer> {
    List<Props> findByStatus(String status);
}

