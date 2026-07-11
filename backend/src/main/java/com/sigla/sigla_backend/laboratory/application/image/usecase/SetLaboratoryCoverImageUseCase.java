package com.sigla.sigla_backend.laboratory.application.image.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.laboratory.application.image.dto.LaboratoryImageResponse;
import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryImageNotFoundException;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaRepository;

@Service
public class SetLaboratoryCoverImageUseCase {

    private final LaboratoryImageJpaRepository laboratoryImageRepository;

    public SetLaboratoryCoverImageUseCase(LaboratoryImageJpaRepository laboratoryImageRepository) {
        this.laboratoryImageRepository = laboratoryImageRepository;
    }

    @Transactional
    public List<LaboratoryImageResponse> execute(UUID laboratoryId, UUID imageId) {
        laboratoryImageRepository.findByIdAndLaboratoryId(imageId, laboratoryId)
                .orElseThrow(() -> new LaboratoryImageNotFoundException("La imagen del laboratorio no existe"));

        var images = laboratoryImageRepository.findByLaboratoryId(laboratoryId);
        for (var image : images) {
            image.setCover(image.getId().equals(imageId));
        }
        laboratoryImageRepository.saveAll(images);

        return laboratoryImageRepository.findByLaboratoryIdOrderByCoverDescCreatedAtAsc(laboratoryId).stream()
                .map(this::toResponse)
                .toList();
    }

    private LaboratoryImageResponse toResponse(LaboratoryImageJpaEntity entity) {
        return new LaboratoryImageResponse(entity.getId(), entity.getLaboratoryId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt(), entity.isCover());
    }
}
