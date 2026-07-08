package com.sigla.sigla_backend.dashboard.application.dto;

public record LaboratoryStatusCountsResponse(
        long active,
        long underMaintenance,
        long closed) {
}
