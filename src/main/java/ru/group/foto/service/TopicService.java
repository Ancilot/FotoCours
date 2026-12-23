package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.TopicDto;
import ru.group.foto.entity.Topic;
import ru.group.foto.mapper.TopicMapper;
import ru.group.foto.repository.TopicRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class TopicService {
    private final TopicRepository repository;
    private final TopicMapper mapper;

    public TopicService(TopicRepository repository, TopicMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<TopicDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public TopicDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("topic not found: " + id)));
    }

    public TopicDto create(Topic entity) {
        return mapper.toDto(repository.save(entity));
    }

    public TopicDto update(Integer id, Topic entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("topic not found: " + id);
        }
        entity.setIdTopic(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("topic not found: " + id);
        }
        repository.deleteById(id);
    }
}

