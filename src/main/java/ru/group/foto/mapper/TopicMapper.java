package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.TopicDto;
import ru.group.foto.entity.Topic;

@Component
public class TopicMapper {
    public TopicDto toDto(Topic entity) {
        return new TopicDto(entity.getIdTopic(), entity.getTopic());
    }

    public Topic toEntity(TopicDto dto) {
        Topic entity = new Topic();
        entity.setIdTopic(dto.idTopic());
        entity.setTopic(dto.topic());
        return entity;
    }
}

