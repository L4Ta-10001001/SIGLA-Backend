package com.sigla.sigla_backend.incident.application.incidenttype.command;

import java.util.UUID;

public record UpdateIncidentTypeCommand(
        UUID id,
        String name,
        String description
) {}
