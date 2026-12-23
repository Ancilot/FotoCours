package ru.group.foto.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "booking", schema = "studio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_booking")
    private Integer idBooking;

    @Column(name = "client", nullable = false)
    private Integer client;

    @Column(name = "photographer", nullable = false)
    private Integer photographer;

    @Column(name = "location_booking", nullable = false)
    private Integer locationBooking;

    @Column(name = "number_people", nullable = false)
    private Integer numberPeople;

    @Column(name = "props")
    private Integer props;

    @Column(name = "date_time_start", nullable = false)
    private OffsetDateTime dateTimeStart;

    @Column(name = "date_time_finish", nullable = false)
    private OffsetDateTime dateTimeFinish;

    @Column(name = "finish_price", nullable = false)
    private BigDecimal finishPrice;

    @Column(name = "state_b", nullable = false)
    private String stateB;

    @Column(name = "date_booking", nullable = false)
    private LocalDate dateBooking;

    public Integer getIdBooking() { return idBooking; }
    public void setIdBooking(Integer idBooking) { this.idBooking = idBooking; }
    public Integer getClient() { return client; }
    public void setClient(Integer client) { this.client = client; }
    public Integer getPhotographer() { return photographer; }
    public void setPhotographer(Integer photographer) { this.photographer = photographer; }
    public Integer getLocationBooking() { return locationBooking; }
    public void setLocationBooking(Integer locationBooking) { this.locationBooking = locationBooking; }
    public Integer getNumberPeople() { return numberPeople; }
    public void setNumberPeople(Integer numberPeople) { this.numberPeople = numberPeople; }
    public Integer getProps() { return props; }
    public void setProps(Integer props) { this.props = props; }
    public OffsetDateTime getDateTimeStart() { return dateTimeStart; }
    public void setDateTimeStart(OffsetDateTime dateTimeStart) { this.dateTimeStart = dateTimeStart; }
    public OffsetDateTime getDateTimeFinish() { return dateTimeFinish; }
    public void setDateTimeFinish(OffsetDateTime dateTimeFinish) { this.dateTimeFinish = dateTimeFinish; }
    public BigDecimal getFinishPrice() { return finishPrice; }
    public void setFinishPrice(BigDecimal finishPrice) { this.finishPrice = finishPrice; }
    public String getStateB() { return stateB; }
    public void setStateB(String stateB) { this.stateB = stateB; }
    public LocalDate getDateBooking() { return dateBooking; }
    public void setDateBooking(LocalDate dateBooking) { this.dateBooking = dateBooking; }
}

