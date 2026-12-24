package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.ScheduleDto;
import ru.group.foto.mapper.ScheduleMapper;
import ru.group.foto.service.ScheduleService;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {
    private final ScheduleService service;
    private final ScheduleMapper mapper;

    public ScheduleController(ScheduleService service, ScheduleMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<ScheduleDto> findAll(@RequestParam(required = false) Integer photographerId) {
        return service.findAll(photographerId);
    }

    @GetMapping("/{id}")
    public ScheduleDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScheduleDto create(@RequestBody ScheduleDto dto) {
        return service.create(mapper.toEntity(dto));
    }

    @PutMapping("/{id}")
    public ScheduleDto update(@PathVariable Integer id, @RequestBody ScheduleDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}