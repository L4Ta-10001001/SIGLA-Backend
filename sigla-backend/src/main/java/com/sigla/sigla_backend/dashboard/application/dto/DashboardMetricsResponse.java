package com.sigla.sigla_backend.dashboard.application.dto;

import java.time.Instant;
import java.time.LocalDate;

public record DashboardMetricsResponse(
        String scope,
        Instant generatedAt,
        LocalDate from,
        LocalDate to,
        long totalSessions,
        long completedSessions,
        long cancelledSessions,
        double averageOccupancyPercent,
        double averageRegisteredStudentCount,
        double averageAttendedStudentCount) {
}
