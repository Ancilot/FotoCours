package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PriceServicesDto;
import ru.group.foto.mapper.PriceServicesMapper;
import ru.group.foto.service.PriceServicesService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/service-prices")
public class PriceServicesController {
    private final PriceServicesService service;
    private final PriceServicesMapper mapper;

    public PriceServicesController(PriceServicesService service, PriceServicesMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PriceServicesDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PriceServicesDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PriceServicesDto create(@RequestBody PriceServicesDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PriceServicesDto update(@PathVariable Integer id, @RequestBody PriceServicesDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

