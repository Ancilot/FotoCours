package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PriceLocationDto;
import ru.group.foto.entity.PriceLocation;

@Component
public class PriceLocationMapper {
    public PriceLocationDto toDto(PriceLocation entity) {
        return new PriceLocationDto(
                entity.getIdPrice(),
                entity.getLocationPrice(),
                entity.getPrice(),
                entity.getDatePrice()
        );
    }

    public PriceLocation toEntity(PriceLocationDto dto) {
        PriceLocation entity = new PriceLocation();
        entity.setIdPrice(dto.idPrice());
        entity.setLocationPrice(dto.locationPrice());
        entity.setPrice(dto.price());
        entity.setDatePrice(dto.datePrice());
        return entity;
    }
}

