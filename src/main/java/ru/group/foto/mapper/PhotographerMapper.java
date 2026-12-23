package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PhotographerDto;
import ru.group.foto.entity.Photographer;

@Component
public class PhotographerMapper {
    public PhotographerDto toDto(Photographer entity) {
        return new PhotographerDto(entity.getIdPhotog(), entity.getStatus());
    }

    public Photographer toEntity(PhotographerDto dto) {
        Photographer entity = new Photographer();
        entity.setIdPhotog(dto.idPhotog());
        entity.setStatus(dto.status());
        return entity;
    }
}

