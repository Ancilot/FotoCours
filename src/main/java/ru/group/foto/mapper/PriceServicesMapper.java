package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PriceServicesDto;
import ru.group.foto.entity.PriceServices;

@Component
public class PriceServicesMapper {
    public PriceServicesDto toDto(PriceServices entity) {
        return new PriceServicesDto(
                entity.getIdPrice(),
                entity.getServices(),
                entity.getPrice(),
                entity.getDatePrice()
        );
    }

    public PriceServices toEntity(PriceServicesDto dto) {
        PriceServices entity = new PriceServices();
        entity.setIdPrice(dto.idPrice());
        entity.setServices(dto.services());
        entity.setPrice(dto.price());
        entity.setDatePrice(dto.datePrice());
        return entity;
    }
}

