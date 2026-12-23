package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ClientDto(
        Integer idClient,
        String status
) {}

