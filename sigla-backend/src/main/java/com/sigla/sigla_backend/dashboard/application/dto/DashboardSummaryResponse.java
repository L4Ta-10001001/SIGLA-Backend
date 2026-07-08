package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.Instant;

public record DashboardSummaryResponse(
        Instant generatedAt,
        LaboratoryStatusCountsResponse laboratoryStatusCounts,
        long sessionsTodayCount,
        long freeLaboratoriesCount,
        long occupiedLaboratoriesCount) {
}
