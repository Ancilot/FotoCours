package ru.group.foto.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.group.foto.dto.ScheduleDto;
import ru.group.foto.entity.Schedule;
import ru.group.foto.mapper.ScheduleMapper;
import ru.group.foto.repository.PhotographerRepository;
import ru.group.foto.repository.ScheduleRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

@Service
@Transactional
public class ScheduleService {

    private static final Set<String> ALLOWED_DAYS = Set.of(
            "Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье"
    );

    private final ScheduleRepository repository;
    private final PhotographerRepository photographerRepository;
    private final ScheduleMapper mapper;

    public ScheduleService(
            ScheduleRepository repository,
            PhotographerRepository photographerRepository,
            ScheduleMapper mapper
    ) {
        this.repository = repository;
        this.photographerRepository = photographerRepository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ScheduleDto> findAll(Integer photographerId) {
        List<Schedule> list = photographerId != null
                ? repository.findByPhotographerId(photographerId)
                : repository.findAll();
        return list.stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ScheduleDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("расписание не найдено: " + id)));
    }

    public ScheduleDto create(Schedule entity) {
        validate(entity);
        if (repository.existsByPhotographerIdAndDaySchedule(entity.getPhotographerId(), entity.getDaySchedule())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Расписание на этот день уже существует");
        }
        entity.setIdSh(null);
        try {
            return mapper.toDto(repository.saveAndFlush(entity));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нарушение ограничений расписания");
        }
    }

    public ScheduleDto update(Integer id, Schedule entity) {
        Schedule existing = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("расписание не найдено: " + id));
        validate(entity);
        if (repository.existsByPhotographerIdAndDayScheduleAndIdShNot(
                entity.getPhotographerId(), entity.getDaySchedule(), id
        )) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Расписание на этот день уже существует");
        }
        existing.setPhotographerId(entity.getPhotographerId());
        existing.setDaySchedule(entity.getDaySchedule());
        existing.setStartTime(entity.getStartTime());
        existing.setFinishTime(entity.getFinishTime());
        try {
            return mapper.toDto(repository.saveAndFlush(existing));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нарушение ограничений расписания");
        }
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("расписание не найдено: " + id);
        }
        repository.deleteById(id);
    }

    private void validate(Schedule entity) {
        if (entity.getPhotographerId() == null || entity.getPhotographerId() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Не указан фотограф");
        }
        if (!photographerRepository.existsById(entity.getPhotographerId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Фотограф не найден");
        }
        if (entity.getDaySchedule() == null || !ALLOWED_DAYS.contains(entity.getDaySchedule())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Некорректный день недели");
        }
        if (entity.getStartTime() == null || entity.getFinishTime() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Укажите время начала и окончания");
        }
        if (!entity.getStartTime().isBefore(entity.getFinishTime())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Время начала должно быть меньше времени окончания"
            );
        }
    }
}