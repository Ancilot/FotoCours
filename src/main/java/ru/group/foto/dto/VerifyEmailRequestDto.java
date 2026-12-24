package ru.group.foto.dto;

public record VerifyEmailRequestDto(
        String email,
        String code
) {}