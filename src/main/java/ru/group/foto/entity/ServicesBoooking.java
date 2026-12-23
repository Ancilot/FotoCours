package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "services_boooking", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ServicesBoooking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sb")
    private Integer idSb;

    @Column(name = "services", nullable = false)
    private Integer services;

    @Column(name = "boooking", nullable = false)
    private Integer boooking;

    public Integer getIdSb() { return idSb; }
    public void setIdSb(Integer idSb) { this.idSb = idSb; }
    public Integer getServices() { return services; }
    public void setServices(Integer services) { this.services = services; }
    public Integer getBoooking() { return boooking; }
    public void setBoooking(Integer boooking) { this.boooking = boooking; }
}