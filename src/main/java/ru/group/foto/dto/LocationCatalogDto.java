package ru.group.foto.dto;
import java.math.BigDecimal;
import java.util.List;
public record LocationCatalogDto(
        Integer idLocation,
        String nameLocation,
        String description,
        Integer capacity,
        Integer topicId,
        String themeName,
        BigDecimal pricePerHour,
        String status,
        List<String> photos,
        List<LocationEquipmentSummaryDto> equipment
) {}