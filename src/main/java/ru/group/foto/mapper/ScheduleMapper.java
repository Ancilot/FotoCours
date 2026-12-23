package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.ScheduleDto;
import ru.group.foto.entity.Schedule;

@Component
public class ScheduleMapper {
    public ScheduleDto toDto(Schedule entity) {
        return new ScheduleDto(
                entity.getIdSchedule(),
                entity.getStartTime(),
                entity.getFinishTime(),
                entity.getDaySchedule()
        );
    }

    public Schedule toEntity(ScheduleDto dto) {
        Schedule entity = new Schedule();
        entity.setIdSchedule(dto.idSchedule());
        entity.setStartTime(dto.startTime());
        entity.setFinishTime(dto.finishTime());
        entity.setDaySchedule(dto.daySchedule());
        return entity;
    }
}
