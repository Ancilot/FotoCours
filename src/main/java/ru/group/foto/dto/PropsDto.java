package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PropsDto(
        Integer idProps,
        String nameProps,
        String description,
        String foto,
        String status
) {}

