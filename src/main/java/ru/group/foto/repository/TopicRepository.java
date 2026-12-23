package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.Topic;

import java.util.Optional;

public interface TopicRepository extends JpaRepository<Topic, Integer> {
    Optional<Topic> findByTopicIgnoreCase(String topic);
}
