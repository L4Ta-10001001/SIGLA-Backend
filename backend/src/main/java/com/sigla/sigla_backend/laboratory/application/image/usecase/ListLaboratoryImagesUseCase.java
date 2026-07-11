package com.sigla.sigla_backend.laboratory.application.image.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.laboratory.application.image.dto.LaboratoryImageResponse;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaEntity;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaRepository;

@Service
public class ListLaboratoryImagesUseCase {

    private final LaboratoryImageJpaRepository laboratoryImageRepository;

    public ListLaboratoryImagesUseCase(LaboratoryImageJpaRepository laboratoryImageRepository) {
        this.laboratoryImageRepository = laboratoryImageRepository;
    }

    public List<LaboratoryImageResponse> execute(UUID laboratoryId) {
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
