package com.sigla.sigla_backend.incident.application.incidenttype.dto;

import com.sigla.sigla_backend.incident.domain.model.IncidentType;

import java.time.Instant;
import java.util.UUID;

public record IncidentTypeResponse(
        UUID id,
        String name,
        String description,
        Instant createdAt,
        Instant updatedAt
) {
    public static IncidentTypeResponse from(IncidentType incidentType) {
        return new IncidentTypeResponse(
                incidentType.id().value(),
                incidentType.name().value(),
                incidentType.description().value(),
                incidentType.createdAt().value(),
                incidentType.updatedAt().value()
        );
    }
}
