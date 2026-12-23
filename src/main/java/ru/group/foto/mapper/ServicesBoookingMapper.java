package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.ServicesBoookingDto;
import ru.group.foto.entity.ServicesBoooking;

@Component
public class ServicesBoookingMapper {
    public ServicesBoookingDto toDto(ServicesBoooking entity) {
        return new ServicesBoookingDto(entity.getIdSb(), entity.getBoooking(), entity.getServices());
    }

    public ServicesBoooking toEntity(ServicesBoookingDto dto) {
        ServicesBoooking entity = new ServicesBoooking();
        entity.setIdSb(dto.idSb());
        entity.setBoooking(dto.boooking());
        entity.setServices(dto.services());
        return entity;
    }
}

