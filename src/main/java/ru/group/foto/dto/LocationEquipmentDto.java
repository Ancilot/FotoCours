package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LocationEquipmentDto(
        Integer idEquipment,
        Integer equipment,
        Integer locationEq,
        Integer quantity
) {}

