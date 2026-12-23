package ru.group.foto.dto;

public record UserStudioDto(
        Integer idUser,
        String email,
        String surname,
        String nameUser,
        String patronomic,
        String pfoneNumber
) {}