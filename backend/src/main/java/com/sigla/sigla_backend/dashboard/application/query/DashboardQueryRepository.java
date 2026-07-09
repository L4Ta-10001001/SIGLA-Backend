package com.sigla.sigla_backend.dashboard.application.query;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardLayoutResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardMetricsResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardOccupancyItemResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.dto.DashboardSummaryResponse;

public interface DashboardQueryRepository {

    DashboardSummaryResponse getSummary(LocalDate today);

    List<DashboardOccupancyItemResponse> getCurrentLaboratoryOccupancy();

    List<DashboardSessionTodayResponse> getSessionsToday(LocalDate today);

    DashboardMetricsResponse getOccupancyMetrics(LocalDate from, LocalDate to);

    DashboardMetricsResponse getLaboratoryMetrics(UUID laboratoryId, LocalDate from, LocalDate to);

    DashboardMetricsResponse getAcademicProgramMetrics(UUID academicProgramId, LocalDate from, LocalDate to);

    DashboardLayoutResponse getLaboratoryLayout(UUID laboratoryId);
}
