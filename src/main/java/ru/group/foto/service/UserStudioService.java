package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.UserStudioDto;
import ru.group.foto.entity.UserStudio;
import ru.group.foto.mapper.UserStudioMapper;
import ru.group.foto.repository.UserStudioRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class UserStudioService {
    private final UserStudioRepository repository;
    private final UserStudioMapper mapper;
    private final JdbcClient jdbcClient;

    public UserStudioService(UserStudioRepository repository, UserStudioMapper mapper, JdbcClient jdbcClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<UserStudioDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public UserStudioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("user_studio not found: " + id)));
    }

    public UserStudioDto create(UserStudio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public UserStudioDto update(Integer id, UserStudio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("user_studio not found: " + id);
        }
        entity.setIdUser(id);
        return mapper.toDto(repository.save(entity));
    }

    public int deleteOrArchive(Integer id) {
        Integer code = jdbcClient.sql("SELECT studio.delete_or_archive_user(:id)")
                .param("id", id)
                .query(Integer.class)
                .single();
        return code != null ? code : 0;
    }
}

