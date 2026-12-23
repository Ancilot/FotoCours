package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.PortfolioDto;
import ru.group.foto.mapper.PortfolioMapper;
import ru.group.foto.service.PortfolioService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {
    private final PortfolioService service;
    private final PortfolioMapper mapper;

    public PortfolioController(PortfolioService service, PortfolioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<PortfolioDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public PortfolioDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public PortfolioDto create(@RequestBody PortfolioDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public PortfolioDto update(@PathVariable Integer id, @RequestBody PortfolioDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

