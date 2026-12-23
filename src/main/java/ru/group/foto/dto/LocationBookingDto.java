package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LocationBookingDto(
        Integer idLocation,
        String nameLocation,
        String description,
        Integer capacity,
        Integer topic,
        String status
) {}

