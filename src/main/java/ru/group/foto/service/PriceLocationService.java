package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PriceLocationDto;
import ru.group.foto.entity.PriceLocation;
import ru.group.foto.mapper.PriceLocationMapper;
import ru.group.foto.repository.PriceLocationRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PriceLocationService {
    private final PriceLocationRepository repository;
    private final PriceLocationMapper mapper;

    public PriceLocationService(PriceLocationRepository repository, PriceLocationMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PriceLocationDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PriceLocationDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("price_location not found: " + id)));
    }

    public PriceLocationDto create(PriceLocation entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PriceLocationDto update(Integer id, PriceLocation entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("price_location not found: " + id);
        }
        entity.setIdPrice(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("price_location not found: " + id);
        }
        repository.deleteById(id);
    }
}

