package ru.group.foto.dto;

public record AuthenticationCreateDto(
        Integer idAut,
        String login,
        String passwordAut,
        String roleAut
) {}

