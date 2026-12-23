package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "props", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Props {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_props")
    private Integer idProps;

    @Column(name = "name_props", nullable = false)
    private String nameProps;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "foto", nullable = false)
    private String foto;

    @Column(name = "status")
    private String status;

    public Integer getIdProps() { return idProps; }
    public void setIdProps(Integer idProps) { this.idProps = idProps; }
    public String getNameProps() { return nameProps; }
    public void setNameProps(String nameProps) { this.nameProps = nameProps; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}