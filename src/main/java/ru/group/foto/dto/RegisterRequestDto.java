package ru.group.foto.dto;

public record RegisterRequestDto(
        String login,
        String password,
        String role,          // "client" или "photographer" (если пусто — по умолчанию "client")
        String email,
        String surname,
        String nameUser,
        String patronomic,
        String phoneNumber
) {}