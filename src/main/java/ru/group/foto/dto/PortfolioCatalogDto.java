package ru.group.foto.dto;
import java.util.List;
public record PortfolioCatalogDto(
        Integer idPortfolio,
        Integer locationPort,
        String locationName,
        Integer photographer,
        String namePortfolio,
        String description,
        List<PortfolioPhotoCatalogDto> photos
) {}