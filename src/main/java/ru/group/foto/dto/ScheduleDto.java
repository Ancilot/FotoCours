package ru.group.foto.dto;

import java.time.LocalTime;

public record ScheduleDto(
        Integer idSchedule,
        LocalTime startTime,
        LocalTime finishTime,
        String daySchedule
) {}

