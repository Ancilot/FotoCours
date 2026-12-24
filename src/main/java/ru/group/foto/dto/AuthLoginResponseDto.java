package ru.group.foto.dto;

public record AuthLoginResponseDto(
        Integer idUser,
        String login,
        String role,
        String email,
        String surname,
        String nameUser,
        String patronomic,
        String phoneNumber
) {}