package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class ReportService {
    private final JdbcClient jdbcClient;

    public ReportService(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public List availableLocations(OffsetDateTime start, OffsetDateTime finish, int people) {
        return jdbcClient.sql("SELECT * FROM studio.get_available_locations(:start, :finish, :people)")
                .param("start", start)
                .param("finish", finish)
                .param("people", people)
                .query()
                .listOfRows();
    }

    public List availablePhotographers(OffsetDateTime start, OffsetDateTime finish) {
        return jdbcClient.sql("SELECT * FROM studio.get_available_photographers(:start, :finish)")
                .param("start", start)
                .param("finish", finish)
                .query()
                .listOfRows();
    }

    public List clientBookingHistory(Integer clientId) {
        return jdbcClient.sql("SELECT * FROM studio.get_client_booking_history(:clientId)")
                .param("clientId", clientId)
                .query()
                .listOfRows();
    }

    public List photographerBookingsByDay(Integer photographerId, String dayRu, boolean includeCancelled) {
        return jdbcClient.sql("SELECT * FROM studio.get_photographer_bookings_by_day(:pid, :dayRu, :inc)")
                .param("pid", photographerId)
                .param("dayRu", dayRu)
                .param("inc", includeCancelled)
                .query()
                .listOfRows();
    }

    public List popularLocations(LocalDate from, LocalDate to, int limit) {
        return jdbcClient.sql("SELECT * FROM studio.get_popular_locations(:from, :to, :limit)")
                .param("from", from)
                .param("to", to)
                .param("limit", limit)
                .query()
                .listOfRows();
    }

    public List popularServices(LocalDate from, LocalDate to, int limit) {
        return jdbcClient.sql("SELECT * FROM studio.get_popular_services(:from, :to, :limit)")
                .param("from", from)
                .param("to", to)
                .param("limit", limit)
                .query()
                .listOfRows();
    }

    public List popularPhotographers(LocalDate from, LocalDate to, int limit) {
        return jdbcClient.sql("SELECT * FROM studio.get_popular_photographers(:from, :to, :limit)")
                .param("from", from)
                .param("to", to)
                .param("limit", limit)
                .query()
                .listOfRows();
    }

    public List revenueReport(LocalDate from, LocalDate to, boolean onlyCompleted) {
        return jdbcClient.sql("SELECT * FROM studio.get_revenue_report(:from, :to, :onlyCompleted)")
                .param("from", from)
                .param("to", to)
                .param("onlyCompleted", onlyCompleted)
                .query()
                .listOfRows();
    }

    public List locationsWorkload(LocalDate from, LocalDate to) {
        return jdbcClient.sql("SELECT * FROM studio.get_locations_workload(:from, :to)")
                .param("from", from)
                .param("to", to)
                .query()
                .listOfRows();
    }

    public BigDecimal calculateBookingPrice(Integer locationId, Integer propsId, List<Integer> serviceIds, LocalDate priceDate) {
        Integer[] servicesArray = (serviceIds == null || serviceIds.isEmpty())
                ? null
                : serviceIds.toArray(Integer[]::new);
        return jdbcClient.sql(
                        "SELECT studio.calculate_booking_price(:locId, :propsId, :services, :priceDate)"
                )
                .param("locId", locationId)
                .param("propsId", propsId)
                .param("services", servicesArray)
                .param("priceDate", priceDate != null ? priceDate : LocalDate.now())
                .query(BigDecimal.class)
                .single();
    }
}