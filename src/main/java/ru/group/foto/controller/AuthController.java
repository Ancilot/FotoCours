package ru.group.foto.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.bind.annotation.*;
import ru.group.foto.dto.AuthLoginResponseDto;
import ru.group.foto.dto.ForgotPasswordRequestDto;
import ru.group.foto.dto.LoginRequestDto;
import ru.group.foto.dto.RegisterRequestDto;
import ru.group.foto.dto.RegisterResponseDto;
import ru.group.foto.dto.ResetPasswordRequestDto;
import ru.group.foto.dto.VerifyEmailRequestDto;
import ru.group.foto.entity.Authentication;
import ru.group.foto.entity.UserStudio;
import ru.group.foto.repository.AuthenticationRepository;
import ru.group.foto.repository.UserStudioRepository;
import ru.group.foto.service.AuthService;

import java.util.Locale;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();
    private final AuthenticationManager authenticationManager;
    private final AuthenticationRepository authenticationRepository;
    private final UserStudioRepository userStudioRepository;
    private final AuthService authService;

    public AuthController(
            AuthenticationManager authenticationManager,
            AuthenticationRepository authenticationRepository,
            UserStudioRepository userStudioRepository,
            AuthService authService
    ) {
        this.authenticationManager = authenticationManager;
        this.authenticationRepository = authenticationRepository;
        this.userStudioRepository = userStudioRepository;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody LoginRequestDto request,
            @RequestHeader(value = "X-Client-App", defaultValue = "web") String clientApp,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse
    ) {
        String loginValue = request.login() == null ? "" : request.login().trim();
        org.springframework.security.core.Authentication springAuth;
        try {
            springAuth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginValue, request.password())
            );
        } catch (AuthenticationException ex) {
            log.warn("Failed login attempt for login='{}' from client='{}'", loginValue, clientApp);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Неверный логин или пароль"));
        }

        Authentication auth = authenticationRepository.findByLogin(loginValue)
                .orElseThrow();
        String role = auth.getRoleAut().trim().toLowerCase(Locale.ROOT);

        if ("android".equalsIgnoreCase(clientApp) && "admin".equals(role)) {
            log.warn("Blocked admin login attempt on mobile client for login='{}'", loginValue);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Неверный логин или пароль"));
        }

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(springAuth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, httpRequest, httpResponse);

        UserStudio user = userStudioRepository.findById(auth.getIdAut()).orElse(null);
        log.info("Successful login for login='{}' role='{}' client='{}'", loginValue, role, clientApp);

        AuthLoginResponseDto response = new AuthLoginResponseDto(
                auth.getIdAut(),
                auth.getLogin(),
                role,
                user != null ? user.getEmail() : null,
                user != null ? user.getSurname() : "",
                user != null ? user.getNameUser() : "",
                user != null ? user.getPatronomic() : null,
                user != null ? user.getPfoneNumber() : null
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity startRegistration(@RequestBody RegisterRequestDto request) {
        authService.startRegistration(request);
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Map.of("message", "Код подтверждения отправлен на почту"));
    }

    @PostMapping("/register/confirm")
    public ResponseEntity<RegisterResponseDto> confirmRegistration(@RequestBody VerifyEmailRequestDto request) {
        RegisterResponseDto created = authService.confirmRegistration(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity forgotPassword(@RequestBody ForgotPasswordRequestDto request) {
        authService.forgotPassword(request);
        return ResponseEntity.ok(Map.of("message", "Код отправлен на почту"));
    }

    @PostMapping("/reset-password")
    public ResponseEntity resetPassword(@RequestBody ResetPasswordRequestDto request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(Map.of("message", "Пароль успешно обновлён"));
    }
}