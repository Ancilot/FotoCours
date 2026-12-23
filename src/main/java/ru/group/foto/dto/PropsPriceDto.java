package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PropsPriceDto(
        Integer idPrice,
        Integer props,
        BigDecimal price,
        LocalDate datePrice
) {}

