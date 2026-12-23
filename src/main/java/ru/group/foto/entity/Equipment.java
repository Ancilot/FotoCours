package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "equipment", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipment")
    private Integer idEquipment;

    @Column(name = "name_equipment", nullable = false)
    private String nameEquipment;

    @Column(name = "description", nullable = false)
    private String description;

    public Integer getIdEquipment() { return idEquipment; }
    public void setIdEquipment(Integer idEquipment) { this.idEquipment = idEquipment; }
    public String getNameEquipment() { return nameEquipment; }
    public void setNameEquipment(String nameEquipment) { this.nameEquipment = nameEquipment; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
