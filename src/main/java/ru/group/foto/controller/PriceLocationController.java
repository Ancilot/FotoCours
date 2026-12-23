package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PriceLocationDto;
import ru.group.foto.mapper.PriceLocationMapper;
import ru.group.foto.service.PriceLocationService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/location-prices")
public class PriceLocationController {
    private final PriceLocationService service;
    private final PriceLocationMapper mapper;

    public PriceLocationController(PriceLocationService service, PriceLocationMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PriceLocationDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PriceLocationDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PriceLocationDto create(@RequestBody PriceLocationDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PriceLocationDto update(@PathVariable Integer id, @RequestBody PriceLocationDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

