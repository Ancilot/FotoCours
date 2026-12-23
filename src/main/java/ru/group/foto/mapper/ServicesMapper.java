package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.ServicesDto;
import ru.group.foto.entity.Services;

@Component
public class ServicesMapper {
    public ServicesDto toDto(Services entity) {
        return new ServicesDto(
                entity.getIdServices(),
                entity.getNameServices(),
                entity.getDescription(),
                entity.getStatus()
        );
    }

    public Services toEntity(ServicesDto dto) {
        Services entity = new Services();
        entity.setIdServices(dto.idServices());
        entity.setNameServices(dto.nameServices());
        entity.setDescription(dto.description());
        entity.setStatus(dto.status());
        return entity;
    }
}

