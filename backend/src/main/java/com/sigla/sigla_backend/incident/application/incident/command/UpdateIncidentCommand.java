package com.sigla.sigla_backend.incident.application.incident.command;

import com.sigla.sigla_backend.incident.domain.model.IncidentPriority;
import com.sigla.sigla_backend.incident.domain.model.IncidentReportKind;
import com.sigla.sigla_backend.incident.domain.model.IncidentSeverity;

import java.util.UUID;

public record UpdateIncidentCommand(
        UUID id,
        UUID laboratoryId,
        UUID equipmentId,
        UUID workstationId,
        UUID typeId,
        String code,
        String description,
        IncidentSeverity severity,
        IncidentPriority priority,
        String institutionalEmail,
        IncidentReportKind reportKind
) {}
