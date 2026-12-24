package ru.group.foto.service;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.group.foto.dto.LocationBookingDto;
import ru.group.foto.dto.LocationCatalogDto;
import ru.group.foto.dto.LocationEquipmentSummaryDto;
import ru.group.foto.entity.Equipment;
import ru.group.foto.entity.InteriorPhoto;
import ru.group.foto.entity.LocationBooking;
import ru.group.foto.entity.PriceLocation;
import ru.group.foto.entity.Topic;
import ru.group.foto.mapper.LocationBookingMapper;
import ru.group.foto.repository.EquipmentRepository;
import ru.group.foto.repository.InteriorPhotoRepository;
import ru.group.foto.repository.LocationBookingRepository;
import ru.group.foto.repository.LocationEquipmentRepository;
import ru.group.foto.repository.PriceLocationRepository;
import ru.group.foto.repository.TopicRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Transactional
public class LocationBookingService {
    private final LocationBookingRepository repository;
    private final LocationBookingMapper mapper;
    private final JdbcClient jdbcClient;
    private final TopicRepository topicRepository;
    private final EquipmentRepository equipmentRepository;
    private final PriceLocationRepository priceLocationRepository;
    private final InteriorPhotoRepository interiorPhotoRepository;
    private final LocationEquipmentRepository locationEquipmentRepository;

    public LocationBookingService(
            LocationBookingRepository repository,
            LocationBookingMapper mapper,
            JdbcClient jdbcClient,
            TopicRepository topicRepository,
            EquipmentRepository equipmentRepository,
            PriceLocationRepository priceLocationRepository,
            InteriorPhotoRepository interiorPhotoRepository,
            LocationEquipmentRepository locationEquipmentRepository
    ) {
        this.repository = repository;
        this.mapper = mapper;
        this.jdbcClient = jdbcClient;
        this.topicRepository = topicRepository;
        this.equipmentRepository = equipmentRepository;
        this.priceLocationRepository = priceLocationRepository;
        this.interiorPhotoRepository = interiorPhotoRepository;
        this.locationEquipmentRepository = locationEquipmentRepository;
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
        return code;
    }

    @Transactional(readOnly = true)
    public List<LocationCatalogDto> findCatalog(String theme, boolean includeArchived) {
        LocalDate today = LocalDate.now();
        Map<Integer, String> topicsById = topicRepository.findAll().stream()
                .collect(Collectors.toMap(Topic::getIdTopic, Topic::getTopic));
        Map<Integer, String> equipmentNamesById = equipmentRepository.findAll().stream()
                .collect(Collectors.toMap(Equipment::getIdEquipment, Equipment::getNameEquipment));

        return repository.findAll().stream()
                .filter(loc -> includeArchived || !"Архив".equalsIgnoreCase(loc.getStatus()))
                .map(loc -> {
                    String themeName = topicsById.getOrDefault(loc.getTopic(), "Без тематики");
                    BigDecimal price = priceLocationRepository
                            .findFirstByLocationPriceAndDatePriceLessThanEqualOrderByDatePriceDescIdPriceDesc(
                                    loc.getIdLocation(), today
                            )
                            .map(PriceLocation::getPrice)
                            .orElse(BigDecimal.ZERO);

                    List<String> photos = interiorPhotoRepository.findByLocationBooking(loc.getIdLocation()).stream()
                            .map(InteriorPhoto::getFoto)
                            .filter(Objects::nonNull)
                            .toList();

                    List<LocationEquipmentSummaryDto> eqList = locationEquipmentRepository
                            .findByLocationEq(loc.getIdLocation()).stream()
                            .map(le -> new LocationEquipmentSummaryDto(
                                    equipmentNamesById.getOrDefault(le.getEquipment(), "Оборудование"),
                                    le.getQuantity()
                            ))
                            .toList();

                    return new LocationCatalogDto(
                            loc.getIdLocation(),
                            loc.getNameLocation(),
                            loc.getDescription(),
                            loc.getCapacity(),
                            loc.getTopic(),
                            themeName,
                            price,
                            loc.getStatus(),
                            photos,
                            eqList
                    );
                })
                .filter(dto -> theme == null || theme.isBlank() || "Все".equalsIgnoreCase(theme)
                        || theme.equalsIgnoreCase(dto.themeName()))
                .toList();
    }
}