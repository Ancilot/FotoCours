package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "portfolio", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Portfolio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_portfolio")
    private Integer idPortfolio;

    @Column(name = "location_port", nullable = false)
    private Integer locationPort;

    @Column(name = "photographer", nullable = false)
    private Integer photographer;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "name_portfolio", nullable = false)
    private String namePortfolio;

    public Integer getIdPortfolio() { return idPortfolio; }
    public void setIdPortfolio(Integer idPortfolio) { this.idPortfolio = idPortfolio; }
    public Integer getLocationPort() { return locationPort; }
    public void setLocationPort(Integer locationPort) { this.locationPort = locationPort; }
    public Integer getPhotographer() { return photographer; }
    public void setPhotographer(Integer photographer) { this.photographer = photographer; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getNamePortfolio() { return namePortfolio; }
    public void setNamePortfolio(String namePortfolio) { this.namePortfolio = namePortfolio; }
}

