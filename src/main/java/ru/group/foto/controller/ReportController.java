package ru.group.foto.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.service.ReportService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/available-locations")
    public List availableLocations(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime finish,
            @RequestParam(defaultValue = "1") int people
    ) {
        return service.availableLocations(start, finish, people);
    }

    @GetMapping("/available-photographers")
    public List availablePhotographers(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime finish
    ) {
        return service.availablePhotographers(start, finish);
    }

    @GetMapping("/clients/{clientId}/bookings")
    public List clientBookings(@PathVariable Integer clientId) {
        return service.clientBookingHistory(clientId);
    }

    @GetMapping("/photographers/{photographerId}/bookings")
    public List photographerBookings(
            @PathVariable Integer photographerId,
            @RequestParam(required = false) String day,
            @RequestParam(defaultValue = "false") boolean includeCancelled
    ) {
        return service.photographerBookingsByDay(photographerId, day, includeCancelled);
    }

    @GetMapping("/popular-locations")
    public List popularLocations(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return service.popularLocations(dateFrom, dateTo, limit);
    }

    @GetMapping("/popular-services")
    public List popularServices(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return service.popularServices(dateFrom, dateTo, limit);
    }

    @GetMapping("/popular-photographers")
    public List popularPhotographers(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return service.popularPhotographers(dateFrom, dateTo, limit);
    }

    @GetMapping("/revenue")
    public List revenue(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo,
            @RequestParam(defaultValue = "false") boolean onlyCompleted
    ) {
        return service.revenueReport(dateFrom, dateTo, onlyCompleted);
    }

    @GetMapping("/locations-workload")
    public List locationsWorkload(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFrom,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateTo
    ) {
        return service.locationsWorkload(dateFrom, dateTo);
    }

    @GetMapping("/calculate-price")
    public Map<String, BigDecimal> calculatePrice(
            @RequestParam Integer locationId,
            @RequestParam(required = false) Integer propsId,
            @RequestParam(required = false) List<Integer> serviceIds,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate priceDate
    ) {
        BigDecimal price = service.calculateBookingPrice(locationId, propsId, serviceIds, priceDate);
        return Map.of("finishPrice", price);
    }
}