package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.TopicPortfolio;

import java.util.List;
import java.util.Optional;

public interface TopicPortfolioRepository extends JpaRepository<TopicPortfolio, Integer> {
    Optional<TopicPortfolio> findByTopicIgnoreCase(String topic);

    List<TopicPortfolio> findAllByOrderByTopicAsc();
}

