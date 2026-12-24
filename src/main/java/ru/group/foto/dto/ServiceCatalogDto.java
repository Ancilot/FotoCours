package ru.group.foto.dto;

import java.math.BigDecimal;

public record ServiceCatalogDto(
        Integer idServices,
        String nameServices,
        String description,
        String status,
        BigDecimal priceRub
) {}