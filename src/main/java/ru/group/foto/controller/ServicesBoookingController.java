package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.ServicesBoookingDto;
import ru.group.foto.mapper.ServicesBoookingMapper;
import ru.group.foto.service.ServicesBoookingService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/booking-services")
public class ServicesBoookingController {
    private final ServicesBoookingService service;
    private final ServicesBoookingMapper mapper;

    public ServicesBoookingController(ServicesBoookingService service, ServicesBoookingMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping public List<ServicesBoookingDto> findAll() { return service.findAll(); }
    @GetMapping("/{id}") public ServicesBoookingDto findById(@PathVariable Integer id) { return service.findById(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public ServicesBoookingDto create(@RequestBody ServicesBoookingDto dto) { return service.create(mapper.toEntity(dto)); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { service.delete(id); }
}
