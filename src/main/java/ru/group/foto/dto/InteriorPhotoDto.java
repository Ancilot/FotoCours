package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record InteriorPhotoDto(
        Integer idPhoto,
        Integer locationBooking,
        String foto
) {}

