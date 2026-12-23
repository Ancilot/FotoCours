package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.PropsPriceDto;
import ru.group.foto.entity.PropsPrice;

@Component
public class PropsPriceMapper {
    public PropsPriceDto toDto(PropsPrice entity) {
        return new PropsPriceDto(
                entity.getIdPrice(),
                entity.getProps(),
                entity.getPrice(),
                entity.getDatePrice()
        );
    }

    public PropsPrice toEntity(PropsPriceDto dto) {
        PropsPrice entity = new PropsPrice();
        entity.setIdPrice(dto.idPrice());
        entity.setProps(dto.props());
        entity.setPrice(dto.price());
        entity.setDatePrice(dto.datePrice());
        return entity;
    }
}

