package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.LocationEquipmentDto;
import ru.group.foto.entity.LocationEquipment;
import ru.group.foto.mapper.LocationEquipmentMapper;
import ru.group.foto.repository.LocationEquipmentRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class LocationEquipmentService {
    private final LocationEquipmentRepository repository;
    private final LocationEquipmentMapper mapper;

    public LocationEquipmentService(LocationEquipmentRepository repository, LocationEquipmentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<LocationEquipmentDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public LocationEquipmentDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("location_equipment not found: " + id)));
    }

    public LocationEquipmentDto create(LocationEquipment entity) {
        return mapper.toDto(repository.save(entity));
    }

    public LocationEquipmentDto update(Integer id, LocationEquipment entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("location_equipment not found: " + id);
        }
        entity.setIdEquipment(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("location_equipment not found: " + id);
        }
        repository.deleteById(id);
    }
}

