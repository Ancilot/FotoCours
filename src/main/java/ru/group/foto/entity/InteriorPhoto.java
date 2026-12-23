package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "interior_photo", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class InteriorPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_photo")
    private Integer idPhoto;

    @Column(name = "location_booking", nullable = false)
    private Integer locationBooking;

    @Column(name = "foto", nullable = false)
    private String foto;

    public Integer getIdPhoto() { return idPhoto; }
    public void setIdPhoto(Integer idPhoto) { this.idPhoto = idPhoto; }
    public Integer getLocationBooking() { return locationBooking; }
    public void setLocationBooking(Integer locationBooking) { this.locationBooking = locationBooking; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}

