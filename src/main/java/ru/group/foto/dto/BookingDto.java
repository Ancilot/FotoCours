package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

public record BookingDto(
        Integer idBooking,
        Integer client,
        Integer photographer,
        Integer locationBooking,
        Integer numberPeople,
        Integer props,
        OffsetDateTime dateTimeStart,
        OffsetDateTime dateTimeFinish,
        BigDecimal finishPrice,
        String stateB,
        LocalDate dateBooking
) {}

