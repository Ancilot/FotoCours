package ru.group.foto.exception;

import jakarta.mail.MessagingException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.net.ConnectException;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity handleResponseStatus(ResponseStatusException ex) {
        String message = ex.getReason() != null && !ex.getReason().isBlank()
                ? ex.getReason()
                : ex.getStatusCode().toString();
        return ResponseEntity.status(ex.getStatusCode())
                .body(Map.of("error", message));
    }
    @ExceptionHandler({MailException.class, MessagingException.class, ConnectException.class})
    public ResponseEntity handleMailOrNetwork(Exception ex) {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("error", "Не удалось отправить письмо: проверьте сеть или SMTP-сервер"));
    }

    @ExceptionHandler(NoSuchElementException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> notFound(NoSuchElementException ex) {
        return Map.of("error", ex.getMessage() != null ? ex.getMessage() : "Не найдено");
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> badRequest(IllegalArgumentException ex) {
        return Map.of("error", ex.getMessage() != null ? ex.getMessage() : "Некорректный запрос");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, String> conflict(DataIntegrityViolationException ex) {
        Throwable root = ex.getMostSpecificCause();
        String raw = root != null && root.getMessage() != null ? root.getMessage() : "";

        String message;
        if (raw.contains("uq_user_studio_phone")) {
            message = "Номер телефона уже используется";
        } else if (raw.contains("uq_user_studio_email_lower")) {
            message = "Email уже зарегистрирован";
        } else if (raw.contains("authentication_login_key") || raw.contains("uq_authentication_login_lower")) {
            message = "Логин уже занят";
        } else if (raw.contains("uq_schedule_photographer_day")) {
            message = "Расписание на этот день уже существует";
        } else {
            message = "Нарушение ограничений данных";
        }
        return Map.of("error", message);
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, String> internal(Exception ex) {
        return Map.of("error", "Internal server error");
    }
}