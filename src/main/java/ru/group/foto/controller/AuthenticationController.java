package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.AuthenticationCreateDto;
import ru.group.foto.dto.AuthenticationDto;
import ru.group.foto.mapper.AuthenticationMapper;
import ru.group.foto.service.AuthenticationService;

import java.util.List;

@RestController
@RequestMapping("/api/authentications")
public class AuthenticationController {
    private final AuthenticationService service;
    private final AuthenticationMapper mapper;

    public AuthenticationController(AuthenticationService service, AuthenticationMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<AuthenticationDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public AuthenticationDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AuthenticationDto create(@RequestBody AuthenticationCreateDto dto) {
        return service.create(mapper.toEntity(dto));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
