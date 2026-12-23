package ru.group.foto.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "props_price", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class PropsPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_price")
    private Integer idPrice;

    @Column(name = "props", nullable = false)
    private Integer props;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "date_price", nullable = false)
    private LocalDate datePrice;

    public Integer getIdPrice() { return idPrice; }
    public void setIdPrice(Integer idPrice) { this.idPrice = idPrice; }
    public Integer getProps() { return props; }
    public void setProps(Integer props) { this.props = props; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public LocalDate getDatePrice() { return datePrice; }
    public void setDatePrice(LocalDate datePrice) { this.datePrice = datePrice; }
}

