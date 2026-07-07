package com.sigla.sigla_backend.incident.application.incidenttype.command;

public record CreateIncidentTypeCommand(
        String name,
        String description
) {}
