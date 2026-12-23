package ru.group.foto.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EquipmentDto(
        Integer idEquipment,
        String nameEquipment,
        String description
) {}
