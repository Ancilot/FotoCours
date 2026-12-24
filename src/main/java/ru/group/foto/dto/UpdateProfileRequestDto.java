package ru.group.foto.dto;

public record UpdateProfileRequestDto(
        String surname,
        String nameUser,
        String patronomic,
        String phoneNumber
) {}