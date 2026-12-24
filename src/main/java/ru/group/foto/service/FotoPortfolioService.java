package ru.group.foto.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;
import ru.group.foto.dto.FotoPortfolioDto;
import ru.group.foto.entity.FotoPortfolio;
import ru.group.foto.mapper.FotoPortfolioMapper;
import ru.group.foto.repository.FotoPortfolioRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
@Transactional
public class FotoPortfolioService {
    private static final Logger log = LoggerFactory.getLogger(FotoPortfolioService.class);

    private final FotoPortfolioRepository repository;
    private final FotoPortfolioMapper mapper;
    private final Path portfolioDir;

    public FotoPortfolioService(
            FotoPortfolioRepository repository,
            FotoPortfolioMapper mapper,
            @Value("${app.upload.portfolio-dir:S:/foto/portfolio}") String portfolioDir
    ) {
        this.repository = repository;
        this.mapper = mapper;
        this.portfolioDir = Path.of(portfolioDir).toAbsolutePath().normalize();
    }

    @Transactional(readOnly = true)
    public List<FotoPortfolioDto> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Transactional(readOnly = true)
    public FotoPortfolioDto findById(Integer id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Запись фото портфолио не найдена: " + id)));
    }

    public FotoPortfolioDto create(FotoPortfolio entity) {
        return mapper.toDto(repository.save(entity));
    }

    public FotoPortfolioDto update(Integer id, FotoPortfolio entity) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Запись фото портфолио не найдена: " + id);
        }
        entity.setIdFoto(id);
        return mapper.toDto(repository.save(entity));
    }

    public void delete(Integer id) {
        FotoPortfolio entity = repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Запись фото портфолио не найдена: " + id));
        String fotoPath = entity.getFoto();
        repository.deleteById(id);
        deleteFileAfterCommit(fotoPath);
    }

    public void deleteFilesByPortfolioId(Integer portfolioId) {
        List<FotoPortfolio> photos = repository.findAllByPortfolio(portfolioId);
        for (FotoPortfolio photo : photos) {
            deleteFileAfterCommit(photo.getFoto());
        }
    }

    public FotoPortfolioDto uploadPhoto(Integer portfolioId, Integer topicId, MultipartFile file) throws IOException {
        if (portfolioId == null || portfolioId <= 0) {
            throw new IllegalArgumentException("Некорректный ID портфолио: " + portfolioId);
        }
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Файл не должен быть пустым");
        }

        Files.createDirectories(portfolioDir);

        String original = file.getOriginalFilename();
        String ext = ".jpg";
        if (original != null) {
            int dot = original.lastIndexOf('.');
            if (dot >= 0 && dot < original.length() - 1) {
                String candidate = original.substring(dot).toLowerCase().replaceAll("[^a-z0-9.]", "");
                if (candidate.matches("\\.(jpg|jpeg|png|webp)")) {
                    ext = candidate;
                }
            }
        }

        String filename = UUID.randomUUID() + ext;
        Path target = portfolioDir.resolve(filename).normalize();
        if (!target.startsWith(portfolioDir)) {
            throw new IllegalArgumentException("Недопустимый путь сохранения файла");
        }

        Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);

        FotoPortfolio entity = new FotoPortfolio();
        entity.setPortfolio(portfolioId);
        entity.setTopic(topicId);
        entity.setFoto("/photos/portfolio/" + filename);

        try {
            return mapper.toDto(repository.save(entity));
        } catch (RuntimeException ex) {
            Files.deleteIfExists(target);
            throw ex;
        }
    }

    private void deleteFileAfterCommit(String fotoPath) {
        if (fotoPath == null || fotoPath.isBlank()) {
            return;
        }
        if (TransactionSynchronizationManager.isSynchronizationActive()) {
            TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
                @Override
                public void afterCommit() {
                    deleteFileNow(fotoPath);
                }
            });
        } else {
            deleteFileNow(fotoPath);
        }
    }

    private void deleteFileNow(String fotoPath) {
        String normalized = fotoPath.replace('\\', '/');
        int markerIdx = normalized.indexOf("/photos/portfolio/");
        String filename = markerIdx >= 0
                ? normalized.substring(markerIdx + "/photos/portfolio/".length())
                : Path.of(normalized).getFileName().toString();

        Path filePath = portfolioDir.resolve(filename).normalize();
        if (!filePath.startsWith(portfolioDir)) {
            log.warn("Пропущено удаление файла вне каталога портфолио: {}", fotoPath);
            return;
        }

        try {
            boolean deleted = Files.deleteIfExists(filePath);
            if (!deleted) {
                log.warn("Файл не найден при удалении: {}", filePath);
            }
        } catch (IOException ex) {
            log.warn("Не удалось удалить файл портфолио {}: {}", filePath, ex.getMessage());
        }// залогировать, чтобы понимать причину на Windows
    }
}