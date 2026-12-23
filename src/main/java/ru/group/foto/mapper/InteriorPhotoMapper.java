package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.InteriorPhotoDto;
import ru.group.foto.entity.InteriorPhoto;

@Component
public class InteriorPhotoMapper {
    public InteriorPhotoDto toDto(InteriorPhoto entity) {
        return new InteriorPhotoDto(entity.getIdPhoto(), entity.getLocationBooking(), entity.getFoto());
    }

    public InteriorPhoto toEntity(InteriorPhotoDto dto) {
        InteriorPhoto entity = new InteriorPhoto();
        entity.setIdPhoto(dto.idPhoto());
        entity.setLocationBooking(dto.locationBooking());
        entity.setFoto(dto.foto());
        return entity;
    }
}

