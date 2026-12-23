package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PortfolioDto(
        Integer idPortfolio,
        Integer locationPort,
        Integer photographer,
        String description,
        String namePortfolio
) {}
