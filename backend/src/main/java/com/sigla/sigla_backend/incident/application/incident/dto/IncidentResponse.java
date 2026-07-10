package com.sigla.sigla_backend.incident.application.incident.dto;

import com.sigla.sigla_backend.incident.domain.model.Incident;
import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentReportKind;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;
import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;

import java.time.Instant;
import java.util.UUID;

public record IncidentResponse(
        UUID id,
        UUID laboratoryId,
        UUID equipmentId,
        UUID workstationId,
        UUID typeId,
        String code,
        Instant date,
        String description,
        IncidentSeverity severity,
        IncidentPriority priority,
        IncidentStatus status,
        String solution,
        String institutionalEmail,
        IncidentReportKind reportKind,
        Instant createdAt,
        Instant updatedAt
) {
    public static IncidentResponse from(Incident incident) {
        return new IncidentResponse(
                incident.id().value(),
                incident.laboratoryId().value(),
                incident.equipmentId().map(equipmentId -> equipmentId.value()).orElse(null),
                incident.workstationId().map(workstationId -> workstationId.value()).orElse(null),
                incident.typeId().value(),
                incident.code().value(),
                incident.date().value(),
                incident.description().value(),
                incident.severity(),
                incident.priority(),
                incident.status(),
                incident.solution().orElse(null),
                incident.institutionalEmail().map(email -> email.value()).orElse(null),
                incident.reportKind(),
                incident.createdAt().value(),
                incident.updatedAt().value()
        );
    }
}
