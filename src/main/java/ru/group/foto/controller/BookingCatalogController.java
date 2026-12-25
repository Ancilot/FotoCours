package ru.group.foto.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.service.BookingCatalogService;
import ru.group.foto.service.BookingCatalogService.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingCatalogController {
    private final BookingCatalogService catalogService;

    public BookingCatalogController(BookingCatalogService catalogService) {
        this.catalogService = catalogService;
    }

    @GetMapping("/available-photographers")
    public List<AvailablePhotographerDto> availablePhotographers(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime startAt,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime finishAt
    ) {
        return catalogService.getAvailablePhotographers(startAt, finishAt);
    }

    @GetMapping("/available-locations")
    public List<AvailableLocationDto> availableLocations(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime startAt,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) OffsetDateTime finishAt,
            @RequestParam(required = false, defaultValue = "1") Integer peopleCount
    ) {
        return catalogService.getAvailableLocations(startAt, finishAt, peopleCount);
    }
    @GetMapping("/photographer/{photographerId}")
    public List<PhotographerBookingDto> photographerBookings(
            @PathVariable Integer photographerId,
            @RequestParam(required = false) String dayRu,
            @RequestParam(required = false, defaultValue = "true") Boolean includeCancelled
    ) {
        return catalogService.getPhotographerBookingsByDay(photographerId, dayRu, includeCancelled);
    }
    @GetMapping("/props")
    public List<ActivePropDto> activeProps(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate priceDate
    ) {
        return catalogService.getActivePropsWithPrice(priceDate);
    }

    @GetMapping("/services")
    public List<ActiveServiceDto> activeServices(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate priceDate
    ) {
        return catalogService.getActiveServicesWithPrice(priceDate);
    }

    @GetMapping("/calculate-price")
    public Map<String, BigDecimal> calculatePrice(
            @RequestParam Integer locationId,
            @RequestParam(required = false) Integer propsId,
            @RequestParam(required = false) List<Integer> serviceIds,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate priceDate
    ) {
        BigDecimal price = catalogService.calculatePrice(locationId, propsId, serviceIds, priceDate);
        return Map.of("price", price);
    }

    @GetMapping("/history/{clientId}")
    public List<ClientBookingHistoryDto> clientHistory(@PathVariable Integer clientId) {
        return catalogService.getClientBookingHistory(clientId);
    }
}