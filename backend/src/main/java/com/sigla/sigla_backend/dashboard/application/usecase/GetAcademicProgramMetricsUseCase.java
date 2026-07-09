package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardMetricsResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class GetAcademicProgramMetricsUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;

    public GetAcademicProgramMetricsUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
    }

    public DashboardMetricsResponse execute(UUID academicProgramId, LocalDate from, LocalDate to) {
        return dashboardQueryRepository.getAcademicProgramMetrics(academicProgramId, from, to);
    }
}
