package com.sigla.sigla_backend.incident.application.incidentimage.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.incident.application.incidentimage.dto.IncidentImageResponse;
import com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage.IncidentImageJpaEntity;
import com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage.IncidentImageJpaRepository;

@Service
public class ListIncidentImagesUseCase {

    private final IncidentImageJpaRepository incidentImageRepository;

    public ListIncidentImagesUseCase(IncidentImageJpaRepository incidentImageRepository) {
        this.incidentImageRepository = incidentImageRepository;
    }

    public List<IncidentImageResponse> execute(UUID incidentId) {
        return incidentImageRepository.findByIncidentId(incidentId).stream()
                .map(this::toResponse)
                .toList();
    }

    private IncidentImageResponse toResponse(IncidentImageJpaEntity entity) {
        return new IncidentImageResponse(entity.getId(), entity.getIncidentId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt());
    }
}
