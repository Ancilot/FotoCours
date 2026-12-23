package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "foto_portfolio", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class FotoPortfolio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_foto")
    private Integer idFoto;

    @Column(name = "portfolio", nullable = false)
    private Integer portfolio;

    @Column(name = "foto", nullable = false)
    private String foto;

    @Column(name = "topic", nullable = false)
    private Integer topic;

    public Integer getIdFoto() { return idFoto; }
    public void setIdFoto(Integer idFoto) { this.idFoto = idFoto; }
    public Integer getPortfolio() { return portfolio; }
    public void setPortfolio(Integer portfolio) { this.portfolio = portfolio; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
    public Integer getTopic() { return topic; }
    public void setTopic(Integer topic) { this.topic = topic; }
}

