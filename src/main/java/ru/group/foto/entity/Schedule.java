package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalTime;

@Entity
@Table(name = "schedule", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Schedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_schedule")
    private Integer idSchedule;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "finish_time", nullable = false)
    private LocalTime finishTime;

    @Column(name = "day_schedule", nullable = false)
    private String daySchedule;

    public Integer getIdSchedule() { return idSchedule; }
    public void setIdSchedule(Integer idSchedule) { this.idSchedule = idSchedule; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getFinishTime() { return finishTime; }
    public void setFinishTime(LocalTime finishTime) { this.finishTime = finishTime; }
    public String getDaySchedule() { return daySchedule; }
    public void setDaySchedule(String daySchedule) { this.daySchedule = daySchedule; }
}

