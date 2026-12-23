package ru.group.foto.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.AuthenticationDto;
import ru.group.foto.entity.Authentication;
import ru.group.foto.mapper.AuthenticationMapper;
import ru.group.foto.repository.AuthenticationRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class AuthenticationService {
    private final AuthenticationRepository repository;
    private final AuthenticationMapper mapper;

    public AuthenticationService(AuthenticationRepository repository, AuthenticationMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<AuthenticationDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public AuthenticationDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("authentication not found: " + id)));
    }

    public AuthenticationDto create(Authentication entity) {
        return mapper.toDto(repository.save(entity));
    }

    public AuthenticationDto update(Integer id, Authentication entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("authentication not found: " + id);
        }
        entity.setIdAut(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("authentication not found: " + id);
        }
        repository.deleteById(id);
    }
}

