package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PropsDto;
import ru.group.foto.entity.Props;

@Component
public class PropsMapper {
    public PropsDto toDto(Props entity) {
        return new PropsDto(
                entity.getIdProps(),
                entity.getNameProps(),
                entity.getDescription(),
                entity.getFoto(),
                entity.getStatus()
        );
    }

    public Props toEntity(PropsDto dto) {
        Props entity = new Props();
        entity.setIdProps(dto.idProps());
        entity.setNameProps(dto.nameProps());
        entity.setDescription(dto.description());
        entity.setFoto(dto.foto());
        entity.setStatus(dto.status());
        return entity;
    }
}

