package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PortfolioDto;
import ru.group.foto.entity.Portfolio;

@Component
public class PortfolioMapper {
    public PortfolioDto toDto(Portfolio entity) {
        return new PortfolioDto(
                entity.getIdPortfolio(),
                entity.getLocationPort(),
                entity.getPhotographer(),
                entity.getDescription(),
                entity.getNamePortfolio()
        );
    }

    public Portfolio toEntity(PortfolioDto dto) {
        Portfolio entity = new Portfolio();
        entity.setIdPortfolio(dto.idPortfolio());
        entity.setLocationPort(dto.locationPort());
        entity.setPhotographer(dto.photographer());
        entity.setDescription(dto.description());
        entity.setNamePortfolio(dto.namePortfolio());
        return entity;
    }
}

