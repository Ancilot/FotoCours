package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.EquipmentDto;
import ru.group.foto.entity.Equipment;
import ru.group.foto.mapper.EquipmentMapper;
import ru.group.foto.repository.EquipmentRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class EquipmentService {
    private final EquipmentRepository repository;
    private final EquipmentMapper mapper;

    public EquipmentService(EquipmentRepository repository, EquipmentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<EquipmentDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public EquipmentDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("equipment not found: " + id)));
    }

    public EquipmentDto create(Equipment entity) {
        return mapper.toDto(repository.save(entity));
    }

    public EquipmentDto update(Integer id, Equipment entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("equipment not found: " + id);
        }
        entity.setIdEquipment(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("equipment not found: " + id);
        }
        repository.deleteById(id);
    }
}

