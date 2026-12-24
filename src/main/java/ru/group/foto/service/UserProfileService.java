package ru.group.foto.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.group.foto.dto.RegisterResponseDto;
import ru.group.foto.dto.UpdateProfileRequestDto;
import ru.group.foto.entity.Authentication;
import ru.group.foto.entity.UserStudio;
import ru.group.foto.repository.AuthenticationRepository;
import ru.group.foto.repository.UserStudioRepository;

@Service
public class UserProfileService {

    private static final String NAME_REGEX = "^[\\p{L} -]+$";
    private static final String PHONE_REGEX = "^(\\+[0-9]{11}|[0-9]{11})$";

    private final UserStudioRepository userStudioRepository;
    private final AuthenticationRepository authenticationRepository;

    public UserProfileService(
            UserStudioRepository userStudioRepository,
            AuthenticationRepository authenticationRepository
    ) {
        this.userStudioRepository = userStudioRepository;
        this.authenticationRepository = authenticationRepository;
    }

    @Transactional
    public RegisterResponseDto updateProfile(Integer userId, UpdateProfileRequestDto req) {
        UserStudio user = userStudioRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));

        String surname = req.surname() == null ? "" : req.surname().trim();
        String nameUser = req.nameUser() == null ? "" : req.nameUser().trim();

        validateNameField(surname, "Фамилия");
        validateNameField(nameUser, "Имя");
        String patronomic = normalizeOptionalPatronomic(req.patronomic());

        String phone = req.phoneNumber() == null ? null : req.phoneNumber().trim();
        if (phone != null && phone.isBlank()) {
            phone = null;
        }
        if (phone != null && !phone.matches(PHONE_REGEX)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Некорректный формат номера телефона");
        }
        if (phone != null && userStudioRepository.existsByPfoneNumberAndIdUserNot(phone, userId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Номер телефона уже используется");
        }

        user.setSurname(surname);
        user.setNameUser(nameUser);
        user.setPatronomic(patronomic);
        user.setPfoneNumber(phone);

        UserStudio saved;
        try {
            saved = userStudioRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Нарушение ограничений профиля");
        }

        Authentication auth = authenticationRepository.findById(userId).orElse(null);
        String login = auth != null ? auth.getLogin() : "";
        String role = auth != null ? auth.getRoleAut() : "client";

        return new RegisterResponseDto(
                saved.getIdUser(),
                login,
                role,
                saved.getEmail(),
                saved.getSurname(),
                saved.getNameUser(),
                saved.getPatronomic(),
                saved.getPfoneNumber()
        );
    }

    private void validateNameField(String value, String fieldLabel) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, fieldLabel + " не может быть пустым");
        }
        if (!value.matches(NAME_REGEX)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    fieldLabel + " может содержать только буквы, пробел и дефис"
            );
        }
    }

    private String normalizeOptionalPatronomic(String raw) {
        if (raw == null) return null;
        String trimmed = raw.trim();
        if (trimmed.isBlank()) return null;
        if (!trimmed.matches(NAME_REGEX)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Отчество может содержать только буквы, пробел и дефис"
            );
        }
        return trimmed;
    }
}