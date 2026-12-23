package ru.group.foto.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.BookingDto;
import ru.group.foto.entity.Booking;
import ru.group.foto.mapper.BookingMapper;
import ru.group.foto.service.BookingService;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;
    private final BookingMapper mapper;

    public BookingController(BookingService service, BookingMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    public record CreateBookingPayload(
            Integer clientId,
            Integer photographerId,
            Integer locationId,
            Integer numberPeople,
            OffsetDateTime dateTimeStart,
            OffsetDateTime dateTimeFinish,
            Integer propsId,
            List<Integer> serviceIds,
            LocalDate priceDate
    ) {}

    @GetMapping
    public List<BookingDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public BookingDto findById(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Integer> create(@RequestBody CreateBookingPayload req) {
        Integer id = service.createBooking(
                req.clientId(),
                req.photographerId(),
                req.locationId(),
                req.numberPeople(),
                req.dateTimeStart(),
                req.dateTimeFinish(),
                req.propsId(),
                req.serviceIds(),
                req.priceDate()
        );
        return Map.of("idBooking", id);
    }

    @PostMapping("/{id}/cancel")
    public Map<String, Boolean> cancel(@PathVariable Integer id) {
        return Map.of("cancelled", service.cancelBooking(id));
    }

    @PostMapping("/complete-past")
    public Map<String, Integer> completePast() {
        return Map.of("updatedCount", service.completePastBookings());
    }

    @PutMapping("/{id}")
    public BookingDto update(@PathVariable Integer id, @RequestBody BookingDto dto) {
        Booking entity = mapper.toEntity(dto);
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}

