package com.sigla.sigla_backend.incident.application.incident.command;

import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;

import java.util.UUID;

public record ChangeIncidentStatusCommand(
        UUID id,
        IncidentStatus status,
        String solution
) {}
