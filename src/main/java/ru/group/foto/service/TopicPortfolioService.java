package ru.group.foto.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.TopicPortfolioDto;
import ru.group.foto.entity.TopicPortfolio;
import ru.group.foto.mapper.TopicPortfolioMapper;
import ru.group.foto.repository.TopicPortfolioRepository;

import java.text.Collator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

@Service
@Transactional
public class TopicPortfolioService {
    private final TopicPortfolioRepository repository;
    private final TopicPortfolioMapper mapper;

    public TopicPortfolioService(TopicPortfolioRepository repository, TopicPortfolioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<TopicPortfolioDto> findAll() {
        Collator collator = Collator.getInstance(Locale.forLanguageTag("ru"));
        collator.setStrength(Collator.PRIMARY);

        return repository.findAllByOrderByTopicAsc().stream()
                .sorted((a, b) -> collator.compare(
                        a.getTopic() == null ? "" : a.getTopic().trim(),
                        b.getTopic() == null ? "" : b.getTopic().trim()
                ))
                .map(mapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public TopicPortfolioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("topic_portfolio not found: " + id)));
    }

    public TopicPortfolioDto create(TopicPortfolio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public TopicPortfolioDto update(Integer id, TopicPortfolio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("topic_portfolio not found: " + id);
        }
        entity.setIdTopic(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("topic_portfolio not found: " + id);
        }
        repository.deleteById(id);
    }
}