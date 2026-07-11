package com.sigla.sigla_backend.laboratory.application.image.usecase;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.laboratory.application.image.dto.LaboratoryImageResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryImageLimitExceededException;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryNotFoundException;
import com.sigla.sigla_backend.laboratory.domain.repository.LaboratoryRepository;
import com.sigla.sigla_backend.laboratory.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;
import com.sigla.sigla_backend.shared.application.storage.ImageUpload;

@Service
public class UploadLaboratoryImageUseCase {

    private static final int MAX_IMAGES = 3;

    private final LaboratoryRepository laboratoryRepository;
    private final LaboratoryImageJpaRepository laboratoryImageRepository;
    private final ImageStoragePort imageStoragePort;

    public UploadLaboratoryImageUseCase(
            LaboratoryRepository laboratoryRepository,
            LaboratoryImageJpaRepository laboratoryImageRepository,
            ImageStoragePort imageStoragePort) {
        this.laboratoryRepository = laboratoryRepository;
        this.laboratoryImageRepository = laboratoryImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public LaboratoryImageResponse execute(UUID laboratoryId, ImageUpload imageUpload) {
        laboratoryRepository.findById(LaboratoryId.of(laboratoryId))
                .orElseThrow(() -> new LaboratoryNotFoundException("El laboratorio solicitado no existe"));

        var existingCount = laboratoryImageRepository.countByLaboratoryId(laboratoryId);
        if (existingCount >= MAX_IMAGES) {
            throw new LaboratoryImageLimitExceededException("El laboratorio solo puede tener hasta 3 imagenes");
        }

        var storedImage = imageStoragePort.upload("laboratories/" + laboratoryId, imageUpload);
        var entity = laboratoryImageRepository.save(new LaboratoryImageJpaEntity(
                UUID.randomUUID(),
                laboratoryId,
                storedImage.fileName(),
                storedImage.contentType(),
                storedImage.sizeBytes(),
                storedImage.storagePath(),
                storedImage.publicUrl(),
                Instant.now(),
                existingCount == 0));

        return toResponse(entity);
    }

    private LaboratoryImageResponse toResponse(LaboratoryImageJpaEntity entity) {
        return new LaboratoryImageResponse(entity.getId(), entity.getLaboratoryId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt(), entity.isCover());
    }
}
