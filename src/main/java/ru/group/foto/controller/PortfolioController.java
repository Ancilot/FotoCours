package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.dto.PortfolioCatalogDto;
import ru.group.foto.dto.PortfolioDto;
import ru.group.foto.mapper.PortfolioMapper;
import ru.group.foto.service.FotoPortfolioService;
import ru.group.foto.service.PortfolioService;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/portfolios")
public class PortfolioController {
    private final PortfolioService service;
    private final PortfolioMapper mapper;
    private final FotoPortfolioService fotoPortfolioService;

    public PortfolioController(
            PortfolioService service,
            PortfolioMapper mapper,
            FotoPortfolioService fotoPortfolioService
    ) {
        this.service = service;
        this.mapper = mapper;
        this.fotoPortfolioService = fotoPortfolioService;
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

    @GetMapping("/catalog")
    public List<PortfolioCatalogDto> findCatalog(
            @RequestParam(required = false) Integer photographerId,
            @RequestParam(required = false) Integer locationId
    ) {
        return service.findCatalog(photographerId, locationId);
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public FotoPortfolioDto uploadPhoto(
            @RequestParam("portfolioId") Integer portfolioId,
            @RequestParam(value = "topicId", required = false) Integer topicId,
            @RequestParam("file") MultipartFile file
    ) throws IOException {
        return fotoPortfolioService.uploadPhoto(portfolioId, topicId, file);
    }
}