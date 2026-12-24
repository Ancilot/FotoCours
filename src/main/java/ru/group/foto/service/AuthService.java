package ru.group.foto.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.group.foto.dto.ForgotPasswordRequestDto;
import ru.group.foto.dto.RegisterRequestDto;
import ru.group.foto.dto.RegisterResponseDto;
import ru.group.foto.dto.ResetPasswordRequestDto;
import ru.group.foto.dto.VerifyEmailRequestDto;
import ru.group.foto.entity.Authentication;
import ru.group.foto.entity.UserStudio;
import ru.group.foto.repository.AuthenticationRepository;
import ru.group.foto.repository.UserStudioRepository;

import java.util.Locale;

@Service
public class AuthService {
    private final AuthenticationRepository authenticationRepository;
    private final UserStudioRepository userStudioRepository;
    private final PasswordEncoder passwordEncoder;
    private final VerificationCodeService verificationCodeService;

    public AuthService(
            AuthenticationRepository authenticationRepository,
            UserStudioRepository userStudioRepository,
            PasswordEncoder passwordEncoder,
            VerificationCodeService verificationCodeService
    ) {
        this.authenticationRepository = authenticationRepository;
        this.userStudioRepository = userStudioRepository;
        this.passwordEncoder = passwordEncoder;
        this.verificationCodeService = verificationCodeService;
    }

    public void startRegistration(RegisterRequestDto req) {
        NormalizedRegistration norm = normalizeAndValidate(req);
        checkUniqueness(norm.login(), norm.email(), norm.phone());

        RegisterRequestDto normalizedReq = new RegisterRequestDto(
                norm.login(),
                req.password(),
                norm.role(),
                norm.email(),
                norm.surname(),
                norm.nameUser(),
                norm.patronomic(),
                norm.phone()
        );

        verificationCodeService.startRegistration(normalizedReq);
    }

    @Transactional
    public RegisterResponseDto confirmRegistration(VerifyEmailRequestDto req) {
        String email = req.email() == null ? "" : req.email().trim().toLowerCase(Locale.ROOT);
        String code = req.code() == null ? "" : req.code().trim();
        if (email.isBlank() || code.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Укажите email и код подтверждения");
        }

        RegisterRequestDto draft = verificationCodeService.consumePendingRegistration(email, code);
        if (draft == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неверный или просроченный код");
        }

        NormalizedRegistration norm = normalizeAndValidate(draft);
        checkUniqueness(norm.login(), norm.email(), norm.phone());

        UserStudio user = new UserStudio();
        user.setEmail(norm.email());
        user.setSurname(norm.surname());
        user.setNameUser(norm.nameUser());
        user.setPatronomic(norm.patronomic());
        user.setPfoneNumber(norm.phone());

        UserStudio savedUser = userStudioRepository.saveAndFlush(user);

        Authentication auth = new Authentication();
        auth.setIdAut(savedUser.getIdUser());
        auth.setLogin(norm.login());
        auth.setPasswordAut(passwordEncoder.encode(draft.password()));
        auth.setRoleAut(norm.role());

        authenticationRepository.save(auth);

        return new RegisterResponseDto(
                savedUser.getIdUser(),
                auth.getLogin(),
                auth.getRoleAut(),
                savedUser.getEmail(),
                savedUser.getSurname(),
                savedUser.getNameUser(),
                savedUser.getPatronomic(),
                savedUser.getPfoneNumber()
        );
    }

    @Transactional(readOnly = true)
    public void forgotPassword(ForgotPasswordRequestDto req) {
        String target = req.emailOrLogin() == null ? "" : req.emailOrLogin().trim();
        if (target.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Укажите email или логин");
        }

        String email;
        if (target.contains("@")) {
            email = target.toLowerCase(Locale.ROOT);
        } else {
            Authentication auth = authenticationRepository.findByLogin(target)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));
            UserStudio user = userStudioRepository.findById(auth.getIdAut())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Профиль не найден"));
            if (user.getEmail() == null || user.getEmail().isBlank()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "У аккаунта не указан email");
            }
            email = user.getEmail().trim().toLowerCase(Locale.ROOT);
        }

        verificationCodeService.sendCode(email, VerificationCodeService.Purpose.RESET_PASSWORD);
    }

    @Transactional
    public void resetPassword(ResetPasswordRequestDto req) {
        String email = req.email() == null ? "" : req.email().trim().toLowerCase(Locale.ROOT);
        String code = req.code() == null ? "" : req.code().trim();
        if (email.isBlank() || code.isBlank() || req.newPassword() == null || req.newPassword().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Заполните email, код и новый пароль");
        }

        boolean ok = verificationCodeService.verifyCode(email, VerificationCodeService.Purpose.RESET_PASSWORD, code);
        if (!ok) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Неверный или просроченный код");
        }

        UserStudio user = userStudioRepository.findByEmailIgnoreCase(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Пользователь не найден"));
        Authentication auth = authenticationRepository.findById(user.getIdUser())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Учётная запись не найдена"));

        auth.setPasswordAut(passwordEncoder.encode(req.newPassword()));
        authenticationRepository.save(auth);
    }

    private NormalizedRegistration normalizeAndValidate(RegisterRequestDto req) {
        String login = req.login() == null ? "" : req.login().trim();
        String email = req.email() == null ? "" : req.email().trim().toLowerCase(Locale.ROOT);
        String surname = req.surname() == null ? "" : req.surname().trim();
        String nameUser = req.nameUser() == null ? "" : req.nameUser().trim();

        if (login.isBlank() || email.isBlank() || req.password() == null || req.password().isBlank()
                || surname.isBlank() || nameUser.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Заполните обязательные поля");
        }

        String phone = req.phoneNumber() == null ? null : req.phoneNumber().trim();
        if (phone != null && phone.isBlank()) {
            phone = null;
        }
        if (phone != null && !phone.matches("^(\\+[0-9]{11}|[0-9]{11})$")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Некорректный формат номера телефона"
            );
        }

        String patronomic = req.patronomic() == null ? null : req.patronomic().trim();
        if (patronomic != null && patronomic.isBlank()) {
            patronomic = null;
        }

        String role = (req.role() == null || req.role().isBlank())
                ? "client"
                : req.role().trim().toLowerCase(Locale.ROOT);

        if (!role.equals("client") && !role.equals("photographer")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Недопустимая роль для регистрации");
        }

        return new NormalizedRegistration(login, email, surname, nameUser, patronomic, phone, role);
    }

    private void checkUniqueness(String login, String email, String phone) {
        if (authenticationRepository.existsByLogin(login)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Логин уже занят");
        }
        if (userStudioRepository.existsByEmailIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email уже зарегистрирован");
        }
        if (phone != null && userStudioRepository.existsByPfoneNumber(phone)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Номер телефона уже используется");
        }
    }


    private record NormalizedRegistration(
            String login,
            String email,
            String surname,
            String nameUser,
            String patronomic,
            String phone,
            String role
    ) {}
}