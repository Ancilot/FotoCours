package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FotoPortfolioDto(
        Integer idFoto,
        Integer portfolio,
        String foto,
        Integer topic
) {}

