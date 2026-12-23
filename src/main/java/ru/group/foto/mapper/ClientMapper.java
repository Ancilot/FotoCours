package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.ClientDto;
import ru.group.foto.entity.Client;

@Component
public class ClientMapper {
    public ClientDto toDto(Client entity) {
        return new ClientDto(entity.getIdClient(), entity.getStatus());
    }

    public Client toEntity(ClientDto dto) {
        Client entity = new Client();
        entity.setIdClient(dto.idClient());
        entity.setStatus(dto.status());
        return entity;
    }
}

