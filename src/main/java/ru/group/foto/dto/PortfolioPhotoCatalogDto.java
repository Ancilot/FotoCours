package ru.group.foto.dto;

public record PortfolioPhotoCatalogDto(
        Integer idFoto,
        String foto,
        Integer topicId,
        String topicName
) {}