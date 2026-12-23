package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.TopicDto;
import ru.group.foto.mapper.TopicMapper;
import ru.group.foto.service.TopicService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/topics")
public class TopicController {
    private final TopicService service;
    private final TopicMapper mapper;

    public TopicController(TopicService service, TopicMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<TopicDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public TopicDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public TopicDto create(@RequestBody TopicDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public TopicDto update(@PathVariable Integer id, @RequestBody TopicDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

