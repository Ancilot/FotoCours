package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.ServiceCatalogDto;
import ru.group.foto.dto.ServicesDto;
import ru.group.foto.mapper.ServicesMapper;
import ru.group.foto.service.ServicesService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/services")
public class ServicesController {
    private final ServicesService service;
    private final ServicesMapper mapper;

    public ServicesController(ServicesService service, ServicesMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<ServicesDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public ServicesDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ServicesDto create(@RequestBody ServicesDto dto) { return service.create(mapper.toEntity(dto)); }
    @PutMapping("/{id}") public ServicesDto update(@PathVariable Integer id, @RequestBody ServicesDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }
    @DeleteMapping("/{id}")
    public Map<String, Integer> delete(@PathVariable Integer id) {
        return Map.of("actionCode", service.deleteOrArchive(id));
    }
    @GetMapping("/catalog")
    public List<ServiceCatalogDto> findCatalog(
            @RequestParam(defaultValue = "false") boolean includeArchived
    ) {
        return service.findCatalog(includeArchived);
    }
}

