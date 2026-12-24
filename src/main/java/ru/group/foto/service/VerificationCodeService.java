package ru.group.foto.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import ru.group.foto.dto.RegisterRequestDto;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VerificationCodeService {

    public enum Purpose {
        REGISTER,
        RESET_PASSWORD
    }

    private record CodeEntry(String code, Instant expiresAt) {}

    public record PendingRegistration(
            RegisterRequestDto request,
            String code,
            Instant expiresAt
    ) {}

    private final JavaMailSender mailSender;
    private final SecureRandom random = new SecureRandom();
    private final Map<String, CodeEntry> codes = new ConcurrentHashMap<>();
    private final Map<String, PendingRegistration> pendingRegistrations = new ConcurrentHashMap<>();

    @Value("${app.mail.from}")
    private String fromAddress;

    @Value("${app.verification.ttl-minutes:10}")
    private long ttlMinutes;

    public VerificationCodeService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void startRegistration(RegisterRequestDto request) {
        String normalizedEmail = normalizeEmail(request.email());
        String code = generateCode();
        Instant expiresAt = Instant.now().plusSeconds(ttlMinutes * 60);

        pendingRegistrations.put(normalizedEmail, new PendingRegistration(request, code, expiresAt));
        try {
            sendEmailCode(normalizedEmail, code, Purpose.REGISTER);
        } catch (RuntimeException ex) {
            pendingRegistrations.remove(normalizedEmail);
            throw ex;
        }
    }

    public RegisterRequestDto consumePendingRegistration(String email, String code) {
        String normalizedEmail = normalizeEmail(email);
        PendingRegistration entry = pendingRegistrations.get(normalizedEmail);
        if (entry == null) {
            return null;
        }
        if (Instant.now().isAfter(entry.expiresAt())) {
            pendingRegistrations.remove(normalizedEmail);
            return null;
        }
        if (code == null || !entry.code().equals(code.trim())) {
            return null;
        }
        pendingRegistrations.remove(normalizedEmail);
        return entry.request();
    }

    public void sendCode(String email, Purpose purpose) {
        String normalizedEmail = normalizeEmail(email);
        String code = generateCode();
        Instant expiresAt = Instant.now().plusSeconds(ttlMinutes * 60);

        String k = key(normalizedEmail, purpose);
        codes.put(k, new CodeEntry(code, expiresAt));
        try {
            sendEmailCode(normalizedEmail, code, purpose);
        } catch (RuntimeException ex) {
            codes.remove(k);
            throw ex;
        }
    }

    public boolean verifyCode(String email, Purpose purpose, String code) {
        String normalizedEmail = normalizeEmail(email);
        String k = key(normalizedEmail, purpose);
        CodeEntry entry = codes.get(k);
        if (entry == null) {
            return false;
        }
        if (Instant.now().isAfter(entry.expiresAt())) {
            codes.remove(k);
            return false;
        }
        boolean matches = code != null && entry.code().equals(code.trim());
        if (matches) {
            codes.remove(k);
        }
        return matches;
    }

    private void sendEmailCode(String normalizedEmail, String code, Purpose purpose) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromAddress);
        message.setTo(normalizedEmail);
        message.setSubject(purpose == Purpose.REGISTER
                ? "Подтверждение почты"
                : "Код восстановления пароля");
        message.setText(buildBody(code, purpose));

        mailSender.send(message);
    }

    private String generateCode() {
        return String.format("%04d", random.nextInt(10_000));
    }

    private String buildBody(String code, Purpose purpose) {
        String action = purpose == Purpose.REGISTER
                ? "подтверждения регистрации"
                : "смены пароля";
        return "Ваш код для " + action + ": " + code + "\n"
                + "Срок действия кода: " + ttlMinutes + " мин.\n"
                + "Если вы не запрашивали это письмо, просто проигнорируйте его.";
    }

    private String key(String email, Purpose purpose) {
        return purpose.name() + ":" + email;
    }

    private String normalizeEmail(String email) {
        return email == null ? "" : email.trim().toLowerCase(Locale.ROOT);
    }
}