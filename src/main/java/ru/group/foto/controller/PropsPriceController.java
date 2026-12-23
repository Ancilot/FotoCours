package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PropsPriceDto;
import ru.group.foto.mapper.PropsPriceMapper;
import ru.group.foto.service.PropsPriceService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/props-prices")
public class PropsPriceController {
    private final PropsPriceService service;
    private final PropsPriceMapper mapper;

    public PropsPriceController(PropsPriceService service, PropsPriceMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PropsPriceDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PropsPriceDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PropsPriceDto create(@RequestBody PropsPriceDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PropsPriceDto update(@PathVariable Integer id, @RequestBody PropsPriceDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

