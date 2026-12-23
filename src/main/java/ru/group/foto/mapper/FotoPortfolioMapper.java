package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.entity.FotoPortfolio;

@Component
public class FotoPortfolioMapper {
    public FotoPortfolioDto toDto(FotoPortfolio entity) {
        return new FotoPortfolioDto(entity.getIdFoto(), entity.getPortfolio(), entity.getFoto(), entity.getTopic());
    }

    public FotoPortfolio toEntity(FotoPortfolioDto dto) {
        FotoPortfolio entity = new FotoPortfolio();
        entity.setIdFoto(dto.idFoto());
        entity.setPortfolio(dto.portfolio());
        entity.setFoto(dto.foto());
        entity.setTopic(dto.topic());
        return entity;
    }
}

