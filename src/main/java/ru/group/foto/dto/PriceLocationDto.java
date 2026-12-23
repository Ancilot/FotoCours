package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PriceLocationDto(
        Integer idPrice,
        Integer locationPrice,
        BigDecimal price,
        LocalDate datePrice
) {}

