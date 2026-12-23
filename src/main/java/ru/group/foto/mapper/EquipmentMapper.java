package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.EquipmentDto;
import ru.group.foto.entity.Equipment;

@Component
public class EquipmentMapper {
    public EquipmentDto toDto(Equipment entity) {
        return new EquipmentDto(entity.getIdEquipment(), entity.getNameEquipment(), entity.getDescription());
    }

    public Equipment toEntity(EquipmentDto dto) {
        Equipment entity = new Equipment();
        entity.setIdEquipment(dto.idEquipment());
        entity.setNameEquipment(dto.nameEquipment());
        entity.setDescription(dto.description());
        return entity;
    }
}

