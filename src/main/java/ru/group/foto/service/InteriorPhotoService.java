package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.InteriorPhotoDto;
import ru.group.foto.entity.InteriorPhoto;
import ru.group.foto.mapper.InteriorPhotoMapper;
import ru.group.foto.repository.InteriorPhotoRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class InteriorPhotoService {
    private final InteriorPhotoRepository repository;
    private final InteriorPhotoMapper mapper;

    public InteriorPhotoService(InteriorPhotoRepository repository, InteriorPhotoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<InteriorPhotoDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public InteriorPhotoDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("interior_photo not found: " + id)));
    }

    public InteriorPhotoDto create(InteriorPhoto entity) {
        return mapper.toDto(repository.save(entity));
    }

    public InteriorPhotoDto update(Integer id, InteriorPhoto entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("interior_photo not found: " + id);
        }
        entity.setIdPhoto(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("interior_photo not found: " + id);
        }
        repository.deleteById(id);
    }
}

