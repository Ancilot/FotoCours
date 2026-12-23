package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.EquipmentDto;
import ru.group.foto.mapper.EquipmentMapper;
import ru.group.foto.service.EquipmentService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentService service;
    private final EquipmentMapper mapper;

    public EquipmentController(EquipmentService service, EquipmentMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<EquipmentDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public EquipmentDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public EquipmentDto create(@RequestBody EquipmentDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public EquipmentDto update(@PathVariable Integer id, @RequestBody EquipmentDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

