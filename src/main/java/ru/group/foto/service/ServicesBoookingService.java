package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.ServicesBoookingDto;
import ru.group.foto.entity.ServicesBoooking;
import ru.group.foto.mapper.ServicesBoookingMapper;
import ru.group.foto.repository.ServicesBoookingRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class ServicesBoookingService {
    private final ServicesBoookingRepository repository;
    private final ServicesBoookingMapper mapper;

    public ServicesBoookingService(ServicesBoookingRepository repository, ServicesBoookingMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ServicesBoookingDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ServicesBoookingDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("services_boooking not found: " + id)));
    }

    public ServicesBoookingDto create(ServicesBoooking entity) {
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("services_boooking not found: " + id);
        }
        repository.deleteById(id);
    }
}

