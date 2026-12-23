package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PropsDto;
import ru.group.foto.entity.Props;
import ru.group.foto.mapper.PropsMapper;
import ru.group.foto.repository.PropsRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PropsService {
    private final PropsRepository repository;
    private final PropsMapper mapper;
    private final JdbcClient jdbcClient;

    public PropsService(PropsRepository repository, PropsMapper mapper, JdbcClient jdbcClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<PropsDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PropsDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("props not found: " + id)));
    }

    public PropsDto create(Props entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PropsDto update(Integer id, Props entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("props not found: " + id);
        }
        entity.setIdProps(id);
        return mapper.toDto(repository.save(entity));
    }

    public int deleteOrArchive(Integer id) {
        Integer code = jdbcClient.sql("SELECT studio.delete_or_archive_props(:id)")
                .param("id", id)
                .query(Integer.class)
                .single();
        return code != null ? code : 0;
    }
}

