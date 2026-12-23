package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PortfolioDto;
import ru.group.foto.entity.Portfolio;
import ru.group.foto.mapper.PortfolioMapper;
import ru.group.foto.repository.PortfolioRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PortfolioService {
    private final PortfolioRepository repository;
    private final PortfolioMapper mapper;

    public PortfolioService(PortfolioRepository repository, PortfolioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PortfolioDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PortfolioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("portfolio not found: " + id)));
    }

    public PortfolioDto create(Portfolio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PortfolioDto update(Integer id, Portfolio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("portfolio not found: " + id);
        }
        entity.setIdPortfolio(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("portfolio not found: " + id);
        }
        repository.deleteById(id);
    }
}

