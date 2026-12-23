package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.TopicPortfolioDto;
import ru.group.foto.entity.TopicPortfolio;

@Component
public class TopicPortfolioMapper {
    public TopicPortfolioDto toDto(TopicPortfolio entity) {
        return new TopicPortfolioDto(entity.getIdTopic(), entity.getTopic());
    }

    public TopicPortfolio toEntity(TopicPortfolioDto dto) {
        TopicPortfolio entity = new TopicPortfolio();
        entity.setIdTopic(dto.idTopic());
        entity.setTopic(dto.topic());
        return entity;
    }
}

