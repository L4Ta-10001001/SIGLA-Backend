package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

import com.sigla.sigla_backend.laboratory.domain.model.LaboratoryStatus;

public record PublicLaboratoryStatusResponse(
        UUID id,
        UUID facultyId,
        UUID categoryId,
        String code,
        String name,
        int capacity,
        LaboratoryStatus status,
        PublicCurrentSessionResponse currentSession,
        PublicNextSessionResponse nextSession,
        PublicInventorySummaryResponse inventorySummary,
        PublicIncidentSummaryResponse incidentSummary) {
}
