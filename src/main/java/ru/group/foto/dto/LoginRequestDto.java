package ru.group.foto.dto;

public record LoginRequestDto(
        String login,
        String password
) {}