package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PhotographerDto;
import ru.group.foto.entity.Photographer;
import ru.group.foto.mapper.PhotographerMapper;
import ru.group.foto.repository.PhotographerRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PhotographerService {
    private final PhotographerRepository repository;
    private final PhotographerMapper mapper;

    public PhotographerService(PhotographerRepository repository, PhotographerMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<PhotographerDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PhotographerDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("photographer not found: " + id)));
    }

    public PhotographerDto create(Photographer entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PhotographerDto update(Integer id, Photographer entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("photographer not found: " + id);
        }
        entity.setIdPhotog(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("photographer not found: " + id);
        }
        repository.deleteById(id);
    }
}

