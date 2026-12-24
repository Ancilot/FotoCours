package ru.group.foto.dto;

public record RegisterResponseDto(
        Integer idUser,
        String login,
        String role,
        String email,
        String surname,
        String nameUser,
        String patronomic,
        String phoneNumber
) {}