package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.TopicPortfolioDto;
import ru.group.foto.mapper.TopicPortfolioMapper;
import ru.group.foto.service.TopicPortfolioService;

import java.util.List;

@RestController
@RequestMapping("/api/portfolio-topics")
public class TopicPortfolioController {
    private final TopicPortfolioService service;
    private final TopicPortfolioMapper mapper;

    public TopicPortfolioController(TopicPortfolioService service, TopicPortfolioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<TopicPortfolioDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public TopicPortfolioDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TopicPortfolioDto create(@RequestBody TopicPortfolioDto dto) {
        return service.create(mapper.toEntity(dto));
    }

    @PutMapping("/{id}")
    public TopicPortfolioDto update(@PathVariable Integer id, @RequestBody TopicPortfolioDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}