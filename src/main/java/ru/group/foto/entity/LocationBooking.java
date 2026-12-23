package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "location_booking", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LocationBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_location")
    private Integer idLocation;

    @Column(name = "name_location", nullable = false)
    private String nameLocation;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    @Column(name = "topic", nullable = false)
    private Integer topic;

    @Column(name = "status")
    private String status;

    public Integer getIdLocation() { return idLocation; }
    public void setIdLocation(Integer idLocation) { this.idLocation = idLocation; }
    public String getNameLocation() { return nameLocation; }
    public void setNameLocation(String nameLocation) { this.nameLocation = nameLocation; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Integer getTopic() { return topic; }
    public void setTopic(Integer topic) { this.topic = topic; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

