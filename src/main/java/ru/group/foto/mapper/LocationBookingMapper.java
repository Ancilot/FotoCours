package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.LocationBookingDto;
import ru.group.foto.entity.LocationBooking;

@Component
public class LocationBookingMapper {
    public LocationBookingDto toDto(LocationBooking entity) {
        return new LocationBookingDto(
                entity.getIdLocation(),
                entity.getNameLocation(),
                entity.getDescription(),
                entity.getCapacity(),
                entity.getTopic(),
                entity.getStatus()
        );
    }

    public LocationBooking toEntity(LocationBookingDto dto) {
        LocationBooking entity = new LocationBooking();
        entity.setIdLocation(dto.idLocation());
        entity.setNameLocation(dto.nameLocation());
        entity.setDescription(dto.description());
        entity.setCapacity(dto.capacity());
        entity.setTopic(dto.topic());
        entity.setStatus(dto.status());
        return entity;
    }
}

