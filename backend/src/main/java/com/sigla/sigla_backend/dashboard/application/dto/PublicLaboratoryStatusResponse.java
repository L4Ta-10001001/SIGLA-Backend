package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;

public record PublicLaboratoryStatusResponse(
        UUID id,
        UUID facultyId,
        String facultyName,
        UUID categoryId,
        String categoryName,
        String code,
        String name,
        int capacity,
        LaboratoryStatus status,
        String buildingName,
        Integer floor,
        String locationDescription,
        String coverImageUrl,
        PublicCurrentSessionResponse currentSession,
        PublicNextSessionResponse nextSession,
        PublicInventorySummaryResponse inventorySummary,
        PublicIncidentSummaryResponse incidentSummary) {
}
