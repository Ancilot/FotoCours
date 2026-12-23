package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.BookingDto;
import ru.group.foto.entity.Booking;
import ru.group.foto.mapper.BookingMapper;
import ru.group.foto.repository.BookingRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class BookingService {
    private final BookingRepository repository;
    private final BookingMapper mapper;
    private final JdbcClient jdbcClient;

    public BookingService(BookingRepository repository, BookingMapper mapper, JdbcClient jdbcClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<BookingDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public BookingDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("booking not found: " + id)));
    }

    public Integer createBooking(
            Integer clientId,
            Integer photographerId,
            Integer locationId,
            Integer numberPeople,
            OffsetDateTime startAt,
            OffsetDateTime finishAt,
            Integer propsId,
            List<Integer> serviceIds,
            LocalDate priceDate
    ) {
        Integer[] servicesArray = (serviceIds == null || serviceIds.isEmpty())
                ? null
                : serviceIds.toArray(Integer[]::new);
        LocalDate effectivePriceDate = priceDate != null ? priceDate : LocalDate.now();

        return jdbcClient.sql("""
                SELECT studio.create_booking(
                    :clientId, :photographerId, :locationId, :numberPeople,
                    :startAt, :finishAt, :propsId, :serviceIds, :priceDate
                )
                """)
                .param("clientId", clientId)
                .param("photographerId", photographerId)
                .param("locationId", locationId)
                .param("numberPeople", numberPeople)
                .param("startAt", startAt)
                .param("finishAt", finishAt)
                .param("propsId", propsId)
                .param("serviceIds", servicesArray)
                .param("priceDate", effectivePriceDate)
                .query(Integer.class)
                .single();
    }

    public boolean cancelBooking(Integer id) {
        Boolean res = jdbcClient.sql("SELECT studio.cancel_booking(:id)")
                .param("id", id)
                .query(Boolean.class)
                .single();
        return Boolean.TRUE.equals(res);
    }

    public int completePastBookings() {
        Integer updated = jdbcClient.sql("SELECT studio.complete_past_bookings()")
                .query(Integer.class)
                .single();
        return updated != null ? updated : 0;
    }

    public BookingDto update(Integer id, Booking entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("booking not found: " + id);
        }
        entity.setIdBooking(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("booking not found: " + id);
        }
        repository.deleteById(id);
    }
}

