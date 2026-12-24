package ru.group.foto.dto;

import java.time.LocalTime;

public record ScheduleDto(
        Integer idSh,
        Integer photographerId,
        LocalTime startTime,
        LocalTime finishTime,
        String daySchedule

) {}