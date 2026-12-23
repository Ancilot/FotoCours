package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.ClientDto;
import ru.group.foto.mapper.ClientMapper;
import ru.group.foto.service.ClientService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
    private final ClientService service;
    private final ClientMapper mapper;

    public ClientController(ClientService service, ClientMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<ClientDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public ClientDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ClientDto create(@RequestBody ClientDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public ClientDto update(@PathVariable Integer id, @RequestBody ClientDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}

