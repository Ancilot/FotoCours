package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.PortfolioCatalogDto;
import ru.group.foto.dto.PortfolioDto;
import ru.group.foto.dto.PortfolioPhotoCatalogDto;
import ru.group.foto.entity.Portfolio;
import ru.group.foto.mapper.PortfolioMapper;
import ru.group.foto.repository.PortfolioRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@Transactional
public class PortfolioService {
    private final PortfolioRepository repository;
    private final PortfolioMapper mapper;
    private final JdbcClient jdbcClient;
    private final FotoPortfolioService fotoPortfolioService;

    public PortfolioService(
            PortfolioRepository repository,
            PortfolioMapper mapper,
            JdbcClient jdbcClient,
            FotoPortfolioService fotoPortfolioService
    ) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
        this.fotoPortfolioService = fotoPortfolioService;
    }

    @Transactional(readOnly = true)
    public List<PortfolioDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public PortfolioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("portfolio not found: " + id)));
    }

    public PortfolioDto create(Portfolio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public PortfolioDto update(Integer id, Portfolio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("portfolio not found: " + id);
        }
        entity.setIdPortfolio(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("portfolio not found: " + id);
        }
        fotoPortfolioService.deleteFilesByPortfolioId(id);
        jdbcClient.sql("DELETE FROM studio.foto_portfolio WHERE portfolio = :id")
                .param("id", id)
                .update();
        repository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public List<PortfolioCatalogDto> findCatalog(Integer photographerId, Integer locationId) {
        StringBuilder sql = new StringBuilder("""
            SELECT
                p.id_portfolio,
                p.location_port,
                lb.name_location AS location_name,
                p.photographer,
                p.name_portfolio,
                p.description,
                fp.id_foto,
                fp.foto,
                fp.topic AS topic_id,
                tp.topic AS topic_name
            FROM studio.portfolio p
            LEFT JOIN studio.location_booking lb
                ON lb.id_location = p.location_port
            LEFT JOIN studio.foto_portfolio fp
                ON fp.portfolio = p.id_portfolio
            LEFT JOIN studio.topic_portfolio tp
                ON tp.id_topic = fp.topic
            WHERE 1=1
            """);

        Map<String, Object> params = new LinkedHashMap<>();
        if (photographerId != null) {
            sql.append(" AND p.photographer = :photographerId");
            params.put("photographerId", photographerId);
        }
        if (locationId != null) {
            sql.append(" AND p.location_port = :locationId");
            params.put("locationId", locationId);
        }
        sql.append(" ORDER BY p.id_portfolio DESC, fp.id_foto ASC");

        var stmt = jdbcClient.sql(sql.toString());
        for (var entry : params.entrySet()) {
            stmt = stmt.param(entry.getKey(), entry.getValue());
        }

        Map<Integer, PortfolioCatalogDto> grouped = new LinkedHashMap<>();
        stmt.query((rs, rowNum) -> {
            int pid = rs.getInt("id_portfolio");
            Integer locationPort = (Integer) rs.getObject("location_port");
            String locationName = rs.getString("location_name");
            Integer photographer = (Integer) rs.getObject("photographer");
            String namePortfolio = rs.getString("name_portfolio");
            String description = rs.getString("description");

            PortfolioCatalogDto current = grouped.computeIfAbsent(pid, id -> new PortfolioCatalogDto(
                    id,
                    locationPort,
                    locationName,
                    photographer,
                    namePortfolio,
                    description,
                    new ArrayList<>()
            ));

            Integer fotoId = (Integer) rs.getObject("id_foto");
            if (fotoId != null) {
                current.photos().add(new PortfolioPhotoCatalogDto(
                        fotoId,
                        rs.getString("foto"),
                        (Integer) rs.getObject("topic_id"),
                        rs.getString("topic_name")
                ));
            }
            return current;
        }).list();

        return List.copyOf(grouped.values());
    }
}