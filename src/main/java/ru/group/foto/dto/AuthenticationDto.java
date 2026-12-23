package ru.group.foto.dto;

public record AuthenticationDto(
        Integer idAut,
        String login,
        String roleAut
) {}

