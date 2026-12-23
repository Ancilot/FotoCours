package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.LocationBookingDto;
import ru.group.foto.entity.LocationBooking;
import ru.group.foto.mapper.LocationBookingMapper;
import ru.group.foto.repository.LocationBookingRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class LocationBookingService {
    private final LocationBookingRepository repository;
    private final LocationBookingMapper mapper;
    private final JdbcClient jdbcClient;

    public LocationBookingService(LocationBookingRepository repository, LocationBookingMapper mapper, JdbcClient jdbcClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<LocationBookingDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public LocationBookingDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("location_booking not found: " + id)));
    }

    public LocationBookingDto create(LocationBooking entity) {
        return mapper.toDto(repository.save(entity));
    }

    public LocationBookingDto update(Integer id, LocationBooking entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("location_booking not found: " + id);
        }
        entity.setIdLocation(id);
        return mapper.toDto(repository.save(entity));
    }

    public int deleteOrArchive(Integer id) {
        Integer code = jdbcClient.sql("SELECT studio.delete_or_archive_location(:id)")
                .param("id", id)
                .query(Integer.class)
                .single();
        return code != null ? code : 0;
    }
}

