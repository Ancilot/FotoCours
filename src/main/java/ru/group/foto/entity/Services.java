package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "services", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Services {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_services")
    private Integer idServices;

    @Column(name = "name_services", nullable = false)
    private String nameServices;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "status")
    private String status;

    public Integer getIdServices() { return idServices; }
    public void setIdServices(Integer idServices) { this.idServices = idServices; }
    public String getNameServices() { return nameServices; }
    public void setNameServices(String nameServices) { this.nameServices = nameServices; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

