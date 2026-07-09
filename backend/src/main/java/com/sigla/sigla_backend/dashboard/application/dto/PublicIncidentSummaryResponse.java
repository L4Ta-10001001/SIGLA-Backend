package com.sigla.sigla_backend.dashboard.application.dto;

public record PublicIncidentSummaryResponse(
        long openIncidents,
        long criticalIncidents,
        long inProgressIncidents) {

    public static PublicIncidentSummaryResponse empty() {
        return new PublicIncidentSummaryResponse(0, 0, 0);
    }
}
