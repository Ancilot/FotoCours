package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.UserStudioDto;
import ru.group.foto.mapper.UserStudioMapper;
import ru.group.foto.service.UserStudioService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserStudioController {
    private final UserStudioService service;
    private final UserStudioMapper mapper;

    public UserStudioController(UserStudioService service, UserStudioMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<UserStudioDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public UserStudioDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public UserStudioDto create(@RequestBody UserStudioDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public UserStudioDto update(@PathVariable Integer id, @RequestBody UserStudioDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}")
    public Map<String, Integer> delete(@PathVariable Integer id) {
        return Map.of("actionCode", service.deleteOrArchive(id));
    }
}
