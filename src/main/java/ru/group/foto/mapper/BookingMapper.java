package ru.group.foto.mapper;

import org.springframework.stereotype.Component;
import ru.group.foto.dto.BookingDto;
import ru.group.foto.entity.Booking;

@Component
public class BookingMapper {
    public BookingDto toDto(Booking entity) {
        return new BookingDto(
                entity.getIdBooking(),
                entity.getClient(),
                entity.getPhotographer(),
                entity.getLocationBooking(),
                entity.getNumberPeople(),
                entity.getProps(),
                entity.getDateTimeStart(),
                entity.getDateTimeFinish(),
                entity.getFinishPrice(),
                entity.getStateB(),
                entity.getDateBooking()
        );
    }

    public Booking toEntity(BookingDto dto) {
        Booking entity = new Booking();
        entity.setIdBooking(dto.idBooking());
        entity.setClient(dto.client());
        entity.setPhotographer(dto.photographer());
        entity.setLocationBooking(dto.locationBooking());
        entity.setNumberPeople(dto.numberPeople());
        entity.setProps(dto.props());
        entity.setDateTimeStart(dto.dateTimeStart());
        entity.setDateTimeFinish(dto.dateTimeFinish());
        entity.setFinishPrice(dto.finishPrice());
        entity.setStateB(dto.stateB());
        entity.setDateBooking(dto.dateBooking());
        return entity;
    }
}

