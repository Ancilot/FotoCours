package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.FotoPortfolio;
import ru.group.foto.entity.InteriorPhoto;

import java.util.List;
import java.util.Optional;

public interface FotoPortfolioRepository extends JpaRepository<FotoPortfolio, Integer> {
    List<FotoPortfolio> findByPortfolio(Integer portfolio);
    List<FotoPortfolio> findByTopic(Integer topic);
    List<FotoPortfolio> findAllByPortfolio(Integer portfolioId);
}

