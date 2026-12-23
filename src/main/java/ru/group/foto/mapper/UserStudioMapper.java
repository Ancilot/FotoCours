package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.UserStudioDto;
import ru.group.foto.entity.UserStudio;

@Component
public class UserStudioMapper {
    public UserStudioDto toDto(UserStudio entity) {
        return new UserStudioDto(
                entity.getIdUser(),
                entity.getEmail(),
                entity.getSurname(),
                entity.getNameUser(),
                entity.getPatronomic(),
                entity.getPfoneNumber()
        );
    }

    public UserStudio toEntity(UserStudioDto dto) {
        UserStudio entity = new UserStudio();
        entity.setIdUser(dto.idUser());
        entity.setEmail(dto.email());
        entity.setSurname(dto.surname());
        entity.setNameUser(dto.nameUser());
        entity.setPatronomic(dto.patronomic());
        entity.setPfoneNumber(dto.pfoneNumber());
        return entity;
    }
}