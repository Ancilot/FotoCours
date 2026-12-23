
package ru.group.foto.entity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "client", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Client {
    @Id
    @Column(name = "id_client")
    private Integer idClient;

    @Column(name = "status")
    private String status;

    public Integer getIdClient() { return idClient; }
    public void setIdClient(Integer idClient) { this.idClient = idClient; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

