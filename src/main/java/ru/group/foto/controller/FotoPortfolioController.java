package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.mapper.FotoPortfolioMapper;
import ru.group.foto.service.FotoPortfolioService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/portfolio-photos")
public class FotoPortfolioController {
    private final FotoPortfolioService service;
    private final FotoPortfolioMapper mapper;

    public FotoPortfolioController(FotoPortfolioService service, FotoPortfolioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<FotoPortfolioDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public FotoPortfolioDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public FotoPortfolioDto create(@RequestBody FotoPortfolioDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public FotoPortfolioDto update(@PathVariable Integer id, @RequestBody FotoPortfolioDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

