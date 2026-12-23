package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.ClientDto;
import ru.group.foto.entity.Client;
import ru.group.foto.mapper.ClientMapper;
import ru.group.foto.repository.ClientRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class ClientService {
    private final ClientRepository repository;
    private final ClientMapper mapper;

    public ClientService(ClientRepository repository, ClientMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<ClientDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ClientDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("client not found: " + id)));
    }

    public ClientDto create(Client entity) {
        return mapper.toDto(repository.save(entity));
    }

    public ClientDto update(Integer id, Client entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("client not found: " + id);
        }
        entity.setIdClient(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("client not found: " + id);
        }
        repository.deleteById(id);
    }
}

