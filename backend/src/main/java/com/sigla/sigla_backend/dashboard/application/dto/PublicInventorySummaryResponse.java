package com.sigla.sigla_backend.dashboard.application.dto;

public record PublicInventorySummaryResponse(
        int totalWorkstations,
        int availableWorkstations,
        int underMaintenance,
        int outOfService) {
}
