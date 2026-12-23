package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PropsDto;
import ru.group.foto.mapper.PropsMapper;
import ru.group.foto.service.PropsService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/props")
public class PropsController {
    private final PropsService service;
    private final PropsMapper mapper;

    public PropsController(PropsService service, PropsMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PropsDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PropsDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PropsDto create(@RequestBody PropsDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PropsDto update(@PathVariable Integer id, @RequestBody PropsDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}")
    public Map<String, Integer> delete(@PathVariable Integer id) {
        return Map.of("actionCode", service.deleteOrArchive(id));
    }
}

