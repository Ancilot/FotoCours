package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.ScheduleDto;
import ru.group.foto.entity.Schedule;
import ru.group.foto.mapper.ScheduleMapper;
import ru.group.foto.repository.ScheduleRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class ScheduleService {
    private final ScheduleRepository repository;
    private final ScheduleMapper mapper;

    public ScheduleService(ScheduleRepository repository, ScheduleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ScheduleDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ScheduleDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("schedule not found: " + id)));
    }

    public ScheduleDto create(Schedule entity) {
        return mapper.toDto(repository.save(entity));
    }

    public ScheduleDto update(Integer id, Schedule entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("schedule not found: " + id);
        }
        entity.setIdSchedule(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("schedule not found: " + id);
        }
        repository.deleteById(id);
    }
}

