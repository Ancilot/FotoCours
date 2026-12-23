package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.LocationEquipmentDto;
import ru.group.foto.mapper.LocationEquipmentMapper;
import ru.group.foto.service.LocationEquipmentService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/location-equipment")
public class LocationEquipmentController {
    private final LocationEquipmentService service;
    private final LocationEquipmentMapper mapper;

    public LocationEquipmentController(LocationEquipmentService service, LocationEquipmentMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<LocationEquipmentDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public LocationEquipmentDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public LocationEquipmentDto create(@RequestBody LocationEquipmentDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public LocationEquipmentDto update(@PathVariable Integer id, @RequestBody LocationEquipmentDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

