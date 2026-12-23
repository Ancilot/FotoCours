package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.InteriorPhotoDto;
import ru.group.foto.mapper.InteriorPhotoMapper;
import ru.group.foto.service.InteriorPhotoService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/interior-photos")
public class InteriorPhotoController {
    private final InteriorPhotoService service;
    private final InteriorPhotoMapper mapper;

    public InteriorPhotoController(InteriorPhotoService service, InteriorPhotoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<InteriorPhotoDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public InteriorPhotoDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public InteriorPhotoDto create(@RequestBody InteriorPhotoDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public InteriorPhotoDto update(@PathVariable Integer id, @RequestBody InteriorPhotoDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

