package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.AuthenticationCreateDto;
import ru.group.foto.dto.AuthenticationDto;
import ru.group.foto.entity.Authentication;

@Component
public class AuthenticationMapper {
    public AuthenticationDto toDto(Authentication entity) {
        return new AuthenticationDto(entity.getIdAut(), entity.getLogin(), entity.getRoleAut());
    }

    public Authentication toEntity(AuthenticationCreateDto dto) {
        Authentication entity = new Authentication();
        entity.setIdAut(dto.idAut());
        entity.setLogin(dto.login());
        entity.setPasswordAut(dto.passwordAut());
        entity.setRoleAut(dto.roleAut());
        return entity;
    }
}

