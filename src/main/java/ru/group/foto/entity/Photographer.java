package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "photographer", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Photographer {
    @Id
    @Column(name = "id_photog")
    private Integer idPhotog;

    @Column(name = "status")
    private String status;

    public Integer getIdPhotog() { return idPhotog; }
    public void setIdPhotog(Integer idPhotog) { this.idPhotog = idPhotog; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

