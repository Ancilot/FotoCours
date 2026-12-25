package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Array;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class BookingCatalogService {
    private final JdbcClient jdbcClient;
    private final DataSource dataSource;

    public BookingCatalogService(JdbcClient jdbcClient, DataSource dataSource) {
        this.jdbcClient = jdbcClient;
        this.dataSource = dataSource;
    }

    public record AvailablePhotographerDto(Integer idPhotog, String fio) {}

    public record AvailableLocationDto(Integer idLocation, String nameLocation, Integer capacity) {}

    public record ActivePropDto(
            Integer idProps,
            String nameProps,
            String description,
            String foto,
            String status,
            BigDecimal price
    ) {}

    public record ActiveServiceDto(
            Integer idServices,
            String nameServices,
            String description,
            String status,
            BigDecimal price
    ) {}

    public record ClientBookingHistoryDto(
            Integer idBooking,
            LocalDate dateBooking,
            OffsetDateTime dateTimeStart,
            OffsetDateTime dateTimeFinish,
            String stateB,
            Integer numberPeople,
            BigDecimal finishPrice,
            Integer idLocation,
            String nameLocation,
            Integer idProps,
            String nameProps,
            Integer idPhotog,
            String photographerFio,
            String servicesList
    ) {}

    public record PhotographerBookingDto(
            Integer idBooking,
            String dayRu,
            LocalDate bookingDate,
            LocalTime timeStart,
            LocalTime timeFinish,
            OffsetDateTime dateTimeStart,
            OffsetDateTime dateTimeFinish,
            String stateB,
            Integer numberPeople,
            BigDecimal finishPrice,
            Integer idClient,
            String clientFio,
            Integer idLocation,
            String nameLocation,
            Integer idProps,
            String nameProps,
            String servicesList
    ) {}

    public List<AvailablePhotographerDto> getAvailablePhotographers(
            OffsetDateTime startAt,
            OffsetDateTime finishAt
    ) {
        return jdbcClient.sql("""
                SELECT id_photog, fio
                FROM studio.get_available_photographers(:startAt, :finishAt)
                """)
                .param("startAt", startAt)
                .param("finishAt", finishAt)
                .query(AvailablePhotographerDto.class)
                .list();
    }

    public List<AvailableLocationDto> getAvailableLocations(
            OffsetDateTime startAt,
            OffsetDateTime finishAt,
            Integer peopleCount
    ) {
        int people = (peopleCount == null || peopleCount < 1) ? 1 : peopleCount;
        return jdbcClient.sql("""
                SELECT id_location, name_location, capacity
                FROM studio.get_available_locations(:startAt, :finishAt, :people)
                """)
                .param("startAt", startAt)
                .param("finishAt", finishAt)
                .param("people", people)
                .query(AvailableLocationDto.class)
                .list();
    }

    public List<ActivePropDto> getActivePropsWithPrice(LocalDate priceDate) {
        LocalDate effectiveDate = priceDate != null ? priceDate : LocalDate.now();
        return jdbcClient.sql("""
                SELECT DISTINCT ON (p.id_props)
                    p.id_props,
                    p.name_props,
                    p.description,
                    p.foto,
                    p.status,
                    COALESCE(pp.price, 0)::numeric(10,2) AS price
                FROM studio.props p
                LEFT JOIN studio.props_price pp
                    ON pp.props = p.id_props
                   AND pp.date_price <= CAST(:priceDate AS date)
                WHERE p.status IS DISTINCT FROM 'Архив'
                ORDER BY p.id_props, pp.date_price DESC NULLS LAST, pp.id_price DESC NULLS LAST
                """)
                .param("priceDate", effectiveDate)
                .query((rs, rowNum) -> new ActivePropDto(
                        (Integer) rs.getObject("id_props"),
                        rs.getString("name_props"),
                        rs.getString("description"),
                        normalizePropPhotoUrl(rs.getString("foto")),
                        rs.getString("status"),
                        rs.getBigDecimal("price")
                ))
                .list();
    }

    private static String normalizePropPhotoUrl(String rawFoto) {
        if (rawFoto == null) {
            return null;
        }
        String trimmed = rawFoto.trim().replace('\\', '/');
        if (trimmed.isEmpty()) {
            return null;
        }
        if (trimmed.startsWith("http://") || trimmed.startsWith("https://")) {
            return trimmed;
        }
        String clean = trimmed.replaceAll("^/+", "");
        if (clean.startsWith("photos/")) {
            return "/" + clean;
        }
        if (clean.startsWith("props/")) {
            return "/photos/" + clean;
        }
        return "/photos/props/" + clean;
    }

    public List<ActiveServiceDto> getActiveServicesWithPrice(LocalDate priceDate) {
        LocalDate effectiveDate = priceDate != null ? priceDate : LocalDate.now();
        return jdbcClient.sql("""
                SELECT DISTINCT ON (s.id_services)
                    s.id_services,
                    s.name_services,
                    s.description,
                    s.status,
                    COALESCE(ps.price, 0)::numeric(10,2) AS price
                FROM studio.services s
                LEFT JOIN studio.price_services ps
                    ON ps.services = s.id_services
                   AND ps.date_price <= CAST(:priceDate AS date)
                WHERE s.status IS DISTINCT FROM 'Архив'
                ORDER BY s.id_services, ps.date_price DESC NULLS LAST, ps.id_price DESC NULLS LAST
                """)
                .param("priceDate", effectiveDate)
                .query(ActiveServiceDto.class)
                .list();
    }

    public BigDecimal calculatePrice(
            Integer locationId,
            Integer propsId,
            List<Integer> serviceIds,
            LocalDate priceDate
    ) {
        if (locationId == null) {
            throw new IllegalArgumentException("Не указана локация");
        }
        LocalDate effectiveDate = priceDate != null ? priceDate : LocalDate.now();
        Integer[] servicesArray = (serviceIds == null || serviceIds.isEmpty())
                ? null
                : serviceIds.toArray(Integer[]::new);

        try (Connection conn = dataSource.getConnection()) {
            Array sqlServiceIds = servicesArray == null
                    ? null
                    : conn.createArrayOf("integer", servicesArray);
            try {
                BigDecimal price = jdbcClient.sql("""
                        SELECT studio.calculate_booking_price(
                            :locationId,
                            :propsId,
                            :serviceIds,
                            CAST(:priceDate AS date)
                        )
                        """)
                        .param("locationId", locationId)
                        .param("propsId", propsId)
                        .param("serviceIds", sqlServiceIds)
                        .param("priceDate", effectiveDate)
                        .query(BigDecimal.class)
                        .single();
                return price != null ? price : BigDecimal.ZERO;
            } finally {
                if (sqlServiceIds != null) {
                    sqlServiceIds.free();
                }
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Ошибка подготовки массива услуг для расчёта цены", ex);
        }
    }

    public List<ClientBookingHistoryDto> getClientBookingHistory(Integer clientId) {
        return jdbcClient.sql("""
                SELECT
                    id_booking,
                    date_booking,
                    date_time_start,
                    date_time_finish,
                    state_b,
                    number_people,
                    finish_price,
                    id_location,
                    name_location,
                    id_props,
                    name_props,
                    id_photog,
                    photographer_fio,
                    services_list
                FROM studio.get_client_booking_history(:clientId)
                """)
                .param("clientId", clientId)
                .query((rs, rowNum) -> {
                    Date dbDate = rs.getDate("date_booking");
                    return new ClientBookingHistoryDto(
                            (Integer) rs.getObject("id_booking"),
                            dbDate != null ? dbDate.toLocalDate() : null,
                            rs.getObject("date_time_start", OffsetDateTime.class),
                            rs.getObject("date_time_finish", OffsetDateTime.class),
                            rs.getString("state_b"),
                            (Integer) rs.getObject("number_people"),
                            rs.getBigDecimal("finish_price"),
                            (Integer) rs.getObject("id_location"),
                            rs.getString("name_location"),
                            (Integer) rs.getObject("id_props"),
                            rs.getString("name_props"),
                            (Integer) rs.getObject("id_photog"),
                            rs.getString("photographer_fio"),
                            rs.getString("services_list")
                    );
                })
                .list();
    }

    public List<PhotographerBookingDto> getPhotographerBookingsByDay(
            Integer photographerId,
            String dayRu,
            Boolean includeCancelled
    ) {
        boolean include = includeCancelled == null || includeCancelled;
        String normalizedDay = (dayRu == null || dayRu.isBlank()) ? null : dayRu.trim();

        return jdbcClient.sql("""
                SELECT
                    id_booking,
                    day_ru,
                    booking_date,
                    time_start,
                    time_finish,
                    date_time_start,
                    date_time_finish,
                    state_b,
                    number_people,
                    finish_price,
                    id_client,
                    client_fio,
                    id_location,
                    name_location,
                    id_props,
                    name_props,
                    services_list
                FROM studio.get_photographer_bookings_by_day(
                    :photographerId,
                    :dayRu,
                    :includeCancelled
                )
                """)
                .param("photographerId", photographerId)
                .param("dayRu", normalizedDay)
                .param("includeCancelled", include)
                .query((rs, rowNum) -> {
                    Date bDate = rs.getDate("booking_date");
                    Time tStart = rs.getTime("time_start");
                    Time tFinish = rs.getTime("time_finish");
                    return new PhotographerBookingDto(
                            (Integer) rs.getObject("id_booking"),
                            rs.getString("day_ru"),
                            bDate != null ? bDate.toLocalDate() : null,
                            tStart != null ? tStart.toLocalTime() : null,
                            tFinish != null ? tFinish.toLocalTime() : null,
                            rs.getObject("date_time_start", OffsetDateTime.class),
                            rs.getObject("date_time_finish", OffsetDateTime.class),
                            rs.getString("state_b"),
                            (Integer) rs.getObject("number_people"),
                            rs.getBigDecimal("finish_price"),
                            (Integer) rs.getObject("id_client"),
                            rs.getString("client_fio"),
                            (Integer) rs.getObject("id_location"),
                            rs.getString("name_location"),
                            (Integer) rs.getObject("id_props"),
                            rs.getString("name_props"),
                            rs.getString("services_list")
                    );
                })
                .list();
    }
}