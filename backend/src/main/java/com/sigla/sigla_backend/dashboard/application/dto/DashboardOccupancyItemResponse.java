package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

public record DashboardOccupancyItemResponse(
        UUID laboratoryId,
        String laboratoryName,
        String laboratoryCode,
        UUID currentSessionId,
        double occupancyPercent,
        int registeredStudentCount,
        int attendedStudentCount) {
}
