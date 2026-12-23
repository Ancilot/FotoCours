package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PriceServicesDto(
        Integer idPrice,
        Integer services,
        BigDecimal price,
        LocalDate datePrice
) {}
