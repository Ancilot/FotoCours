package ru.group.foto.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.group.foto.dto.UserStudioDto;
import ru.group.foto.entity.UserStudio;
import ru.group.foto.mapper.UserStudioMapper;
import ru.group.foto.repository.UserStudioRepository;

import java.util.List;
import java.util.Locale;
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
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден: " + id)));
    }

    public UserStudioDto create(UserStudio entity) {
        normalizeAndValidate(entity);
        if (entity.getEmail() != null && repository.existsByEmailIgnoreCase(entity.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email уже зарегистрирован");
        }
        if (entity.getPfoneNumber() != null && repository.existsByPfoneNumber(entity.getPfoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Номер телефона уже используется");
        }
        try {
            return mapper.toDto(repository.save(entity));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нарушение ограничений данных пользователя");
        }
    }

    public UserStudioDto update(Integer id, UserStudio entity) {
        UserStudio existing = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Пользователь не найден: " + id));
        normalizeAndValidate(entity);

        if (entity.getEmail() != null && repository.existsByEmailIgnoreCaseAndIdUserNot(entity.getEmail(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email уже зарегистрирован");
        }
        if (entity.getPfoneNumber() != null && repository.existsByPfoneNumberAndIdUserNot(entity.getPfoneNumber(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Номер телефона уже используется");
        }

        existing.setEmail(entity.getEmail());
        existing.setSurname(entity.getSurname());
        existing.setNameUser(entity.getNameUser());
        existing.setPatronomic(entity.getPatronomic());
        existing.setPfoneNumber(entity.getPfoneNumber());

        try {
            return mapper.toDto(repository.save(existing));
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нарушение ограничений данных пользователя");
        }
    }

    public int deleteOrArchive(Integer id) {
        Integer code = jdbcClient.sql("SELECT studio.delete_or_archive_user(:id)")
                .param("id", id)
                .query(Integer.class)
                .single();
        return code != null ? code : 0;
    }

    private void normalizeAndValidate(UserStudio entity) {
        if (entity.getEmail() != null) {
            String email = entity.getEmail().trim().toLowerCase(Locale.ROOT);
            entity.setEmail(email.isEmpty() ? null : email);
        }
        if (entity.getSurname() != null) {
            entity.setSurname(entity.getSurname().trim());
        }
        if (entity.getNameUser() != null) {
            entity.setNameUser(entity.getNameUser().trim());
        }
        if (entity.getPatronomic() != null) {
            String patronomic = entity.getPatronomic().trim();
            entity.setPatronomic(patronomic.isEmpty() ? null : patronomic);
        }
        if (entity.getPfoneNumber() != null) {
            String phone = entity.getPfoneNumber().trim();
            entity.setPfoneNumber(phone.isEmpty() ? null : phone);
        }
    }
}