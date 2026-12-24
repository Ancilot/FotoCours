package ru.group.foto.dto;

public record ResetPasswordRequestDto(
        String email,
        String code,
        String newPassword
) {}