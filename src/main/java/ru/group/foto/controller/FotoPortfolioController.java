package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.mapper.FotoPortfolioMapper;
import ru.group.foto.service.FotoPortfolioService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/portfolio-photos")
public class FotoPortfolioController {
    private final FotoPortfolioService service;
    private final FotoPortfolioMapper mapper;

    public FotoPortfolioController(FotoPortfolioService service, FotoPortfolioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<FotoPortfolioDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public FotoPortfolioDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FotoPortfolioDto create(@RequestBody FotoPortfolioDto dto) {
        return service.create(mapper.toEntity(dto));
    }

    @PutMapping("/{id}")
    public FotoPortfolioDto update(@PathVariable Integer id, @RequestBody FotoPortfolioDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public FotoPortfolioDto uploadPhoto(
            @RequestPart("portfolioId") String portfolioIdRaw,
            @RequestPart(value = "topicId", required = false) String topicIdRaw,
            @RequestPart("file") MultipartFile file
    ) throws IOException {
        Integer portfolioId = Integer.valueOf(portfolioIdRaw.trim());
        Integer topicId = (topicIdRaw == null || topicIdRaw.isBlank())
                ? null
                : Integer.valueOf(topicIdRaw.trim());
        return service.uploadPhoto(portfolioId, topicId, file);
    }
}