package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PropsPriceDto;
import ru.group.foto.entity.PropsPrice;
import ru.group.foto.mapper.PropsPriceMapper;
import ru.group.foto.repository.PropsPriceRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PropsPriceService {
    private final PropsPriceRepository repository;
    private final PropsPriceMapper mapper;

    public PropsPriceService(PropsPriceRepository repository, PropsPriceMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PropsPriceDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PropsPriceDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("props_price not found: " + id)));
    }

    public PropsPriceDto create(PropsPrice entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PropsPriceDto update(Integer id, PropsPrice entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("props_price not found: " + id);
        }
        entity.setIdPrice(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("props_price not found: " + id);
        }
        repository.deleteById(id);
    }
}

