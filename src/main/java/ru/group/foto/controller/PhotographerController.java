package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PhotographerDto;
import ru.group.foto.mapper.PhotographerMapper;
import ru.group.foto.service.PhotographerService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/photographers")
public class PhotographerController {
    private final PhotographerService service;
    private final PhotographerMapper mapper;

    public PhotographerController(PhotographerService service, PhotographerMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PhotographerDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PhotographerDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PhotographerDto create(@RequestBody PhotographerDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PhotographerDto update(@PathVariable Integer id, @RequestBody PhotographerDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

