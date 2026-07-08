package com.sigla.sigla_backend.incident.application.incidentimage.usecase;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.incident.application.incidentimage.dto.IncidentImageResponse;
import com.sigla.sigla_backend.incident.domain.exception.IncidentImageLimitExceededException;
import com.sigla.sigla_backend.incident.domain.exception.IncidentNotFoundException;
import com.sigla.sigla_backend.incident.domain.repository.IncidentRepository;
import com.sigla.sigla_backend.incident.domain.valueobject.IncidentId;
import com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage.IncidentImageJpaEntity;
import com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage.IncidentImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;
import com.sigla.sigla_backend.shared.application.storage.ImageUpload;

@Service
public class UploadIncidentImageUseCase {

    private static final int MAX_IMAGES = 3;

    private final IncidentRepository incidentRepository;
    private final IncidentImageJpaRepository incidentImageRepository;
    private final ImageStoragePort imageStoragePort;

    public UploadIncidentImageUseCase(
            IncidentRepository incidentRepository,
            IncidentImageJpaRepository incidentImageRepository,
            ImageStoragePort imageStoragePort) {
        this.incidentRepository = incidentRepository;
        this.incidentImageRepository = incidentImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public IncidentImageResponse execute(UUID incidentId, ImageUpload imageUpload) {
        incidentRepository.findById(IncidentId.of(incidentId))
                .orElseThrow(() -> new IncidentNotFoundException("La incidencia solicitada no existe"));

        if (incidentImageRepository.countByIncidentId(incidentId) >= MAX_IMAGES) {
            throw new IncidentImageLimitExceededException("La incidencia solo puede tener hasta 3 imagenes");
        }

        var storedImage = imageStoragePort.upload("incidents/" + incidentId, imageUpload);
        var entity = incidentImageRepository.save(new IncidentImageJpaEntity(
                UUID.randomUUID(),
                incidentId,
                storedImage.fileName(),
                storedImage.contentType(),
                storedImage.sizeBytes(),
                storedImage.storagePath(),
                storedImage.publicUrl(),
                Instant.now()));

        return toResponse(entity);
    }

    private IncidentImageResponse toResponse(IncidentImageJpaEntity entity) {
        return new IncidentImageResponse(entity.getId(), entity.getIncidentId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt());
    }
}
