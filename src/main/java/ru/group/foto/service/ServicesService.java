package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.ServiceCatalogDto;
import ru.group.foto.dto.ServicesDto;
import ru.group.foto.entity.Services;
import ru.group.foto.mapper.ServicesMapper;
import ru.group.foto.repository.ServicesRepository;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Transactional
public class ServicesService {
    private final ServicesRepository repository;
    private final ServicesMapper mapper;
    private final JdbcClient jdbcClient;

    public ServicesService(ServicesRepository repository, ServicesMapper mapper, JdbcClient jdbcClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<ServicesDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public ServicesDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("services not found: " + id)));
    }

    public ServicesDto create(Services entity) {
        return mapper.toDto(repository.save(entity));
    }

    public ServicesDto update(Integer id, Services entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("services not found: " + id);
        }
        entity.setIdServices(id);
        return mapper.toDto(repository.save(entity));
    }

    public int deleteOrArchive(Integer id) {
        Integer code = jdbcClient.sql("SELECT studio.delete_or_archive_service(:id)")
                .param("id", id)
                .query(Integer.class)
                .single();
        return code != null ? code : 0;
    }

    @Transactional(readOnly = true)
    public List<ServiceCatalogDto> findCatalog(boolean includeArchived) {
        String sql = """
            SELECT
                s.id_services,
                s.name_services,
                s.description,
                s.status,
                COALESCE(latest_price.price, 0) AS price_rub
            FROM studio.services s
            LEFT JOIN LATERAL (
                SELECT ps.price
                FROM studio.price_services ps
                WHERE ps.services = s.id_services
                  AND ps.date_price <= CURRENT_DATE
                ORDER BY ps.date_price DESC, ps.id_price DESC
                LIMIT 1
            ) latest_price ON true
            WHERE (:includeArchived OR s.status IS DISTINCT FROM 'Архив')
            ORDER BY s.id_services
            """;

        return jdbcClient.sql(sql)
                .param("includeArchived", includeArchived)
                .query((rs, rowNum) -> new ServiceCatalogDto(
                        rs.getInt("id_services"),
                        rs.getString("name_services"),
                        rs.getString("description"),
                        rs.getString("status"),
                        rs.getBigDecimal("price_rub")
                ))
                .list();
    }
}

