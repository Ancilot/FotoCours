package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.LocationBookingDto;
import ru.group.foto.dto.LocationCatalogDto;
import ru.group.foto.mapper.LocationBookingMapper;
import ru.group.foto.service.LocationBookingService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/locations")
public class LocationBookingController {
    private final LocationBookingService service;
    private final LocationBookingMapper mapper;

    public LocationBookingController(LocationBookingService service, LocationBookingMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public List<LocationBookingDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/catalog")
    public List<LocationCatalogDto> findCatalog(
            @RequestParam(required = false) String theme,
            @RequestParam(defaultValue = "false") boolean includeArchived
    ) {
        return service.findCatalog(theme, includeArchived);
    }

    @GetMapping("/{id}")
    public LocationBookingDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LocationBookingDto create(@RequestBody LocationBookingDto dto) {
        return service.create(mapper.toEntity(dto));
    }

    @PutMapping("/{id}")
    public LocationBookingDto update(@PathVariable Integer id, @RequestBody LocationBookingDto dto) {
        return service.update(id, mapper.toEntity(dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Integer> delete(@PathVariable Integer id) {
        return Map.of("actionCode", service.deleteOrArchive(id));
    }
}