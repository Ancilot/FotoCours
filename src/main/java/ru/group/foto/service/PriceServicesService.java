package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PriceServicesDto;
import ru.group.foto.entity.PriceServices;
import ru.group.foto.mapper.PriceServicesMapper;
import ru.group.foto.repository.PriceServicesRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PriceServicesService {
    private final PriceServicesRepository repository;
    private final PriceServicesMapper mapper;

    public PriceServicesService(PriceServicesRepository repository, PriceServicesMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PriceServicesDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PriceServicesDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("price_services not found: " + id)));
    }

    public PriceServicesDto create(PriceServices entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PriceServicesDto update(Integer id, PriceServices entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("price_services not found: " + id);
        }
        entity.setIdPrice(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("price_services not found: " + id);
        }
        repository.deleteById(id);
    }
}

