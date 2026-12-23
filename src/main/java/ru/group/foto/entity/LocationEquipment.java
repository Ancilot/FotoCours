package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "location_equipment", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class LocationEquipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_equipment")
    private Integer idEquipment;

    @Column(name = "equipment", nullable = false)
    private Integer equipment;

    @Column(name = "location_eq", nullable = false)
    private Integer locationEq;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    public Integer getIdEquipment() { return idEquipment; }
    public void setIdEquipment(Integer idEquipment) { this.idEquipment = idEquipment; }
    public Integer getEquipment() { return equipment; }
    public void setEquipment(Integer equipment) { this.equipment = equipment; }
    public Integer getLocationEq() { return locationEq; }
    public void setLocationEq(Integer locationEq) { this.locationEq = locationEq; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}

