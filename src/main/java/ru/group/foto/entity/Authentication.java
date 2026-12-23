package ru.group.foto.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "authentication", schema = "studio")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Authentication {
    @Id
    @Column(name = "id_aut")
    private Integer idAut;

    @Column(name = "login", nullable = false, length = 50)
    private String login;

    @Column(name = "password_aut", nullable = false, length = 255)
    private String passwordAut;

    @Column(name = "role_aut", nullable = false, length = 50)
    private String roleAut;

    public Integer getIdAut() { return idAut; }
    public void setIdAut(Integer idAut) { this.idAut = idAut; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getPasswordAut() { return passwordAut; }
    public void setPasswordAut(String passwordAut) { this.passwordAut = passwordAut; }
    public String getRoleAut() { return roleAut; }
    public void setRoleAut(String roleAut) { this.roleAut = roleAut; }

}
