package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.LocationEquipmentDto;
import ru.group.foto.entity.LocationEquipment;

@Component
public class LocationEquipmentMapper {
    public LocationEquipmentDto toDto(LocationEquipment entity) {
        return new LocationEquipmentDto(
                entity.getIdEquipment(),
                entity.getEquipment(),
                entity.getLocationEq(),
                entity.getQuantity()
        );
    }

    public LocationEquipment toEntity(LocationEquipmentDto dto) {
        LocationEquipment entity = new LocationEquipment();
        entity.setIdEquipment(dto.idEquipment());
        entity.setEquipment(dto.equipment());
        entity.setLocationEq(dto.locationEq());
        entity.setQuantity(dto.quantity());
        return entity;
    }
}

