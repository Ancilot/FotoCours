package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "user_studio", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class UserStudio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Integer idUser;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "surname", nullable = false)
    private String surname;

    @Column(name = "name_user", nullable = false)
    private String nameUser;

    @Column(name = "patronomic")
    private String patronomic;

    @Column(name = "pfone_number", nullable = false)
    private String pfoneNumber;

    public Integer getIdUser() { return idUser; }
    public void setIdUser(Integer idUser) { this.idUser = idUser; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getNameUser() { return nameUser; }
    public void setNameUser(String nameUser) { this.nameUser = nameUser; }
    public String getPatronomic() { return patronomic; }
    public void setPatronomic(String patronomic) { this.patronomic = patronomic; }
    public String getPfoneNumber() { return pfoneNumber; }
    public void setPfoneNumber(String pfoneNumber) { this.pfoneNumber = pfoneNumber; }
}