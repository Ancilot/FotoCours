package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.entity.FotoPortfolio;
import ru.group.foto.mapper.FotoPortfolioMapper;
import ru.group.foto.repository.FotoPortfolioRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class FotoPortfolioService {
    private final FotoPortfolioRepository repository;
    private final FotoPortfolioMapper mapper;

    public FotoPortfolioService(FotoPortfolioRepository repository, FotoPortfolioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<FotoPortfolioDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public FotoPortfolioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("foto_portfolio not found: " + id)));
    }

    public FotoPortfolioDto create(FotoPortfolio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public FotoPortfolioDto update(Integer id, FotoPortfolio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("foto_portfolio not found: " + id);
        }
        entity.setIdFoto(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("foto_portfolio not found: " + id);
        }
        repository.deleteById(id);
    }
}

