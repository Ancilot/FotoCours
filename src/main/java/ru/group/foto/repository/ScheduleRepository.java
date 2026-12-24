package ru.group.foto.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.group.foto.entity.Schedule;

import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
    List<Schedule> findByPhotographerId(Integer photographerId);
    List<Schedule> findByDaySchedule(String daySchedule);
    boolean existsByPhotographerIdAndDaySchedule(Integer photographerId, String daySchedule);
    boolean existsByPhotographerIdAndDayScheduleAndIdShNot(
            Integer photographerId,
            String daySchedule,
            Integer idSh
    );
}