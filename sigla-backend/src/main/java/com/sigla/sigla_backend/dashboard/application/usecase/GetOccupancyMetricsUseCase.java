package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardMetricsResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class GetOccupancyMetricsUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;

    public GetOccupancyMetricsUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
    }

    public DashboardMetricsResponse execute(LocalDate from, LocalDate to) {
        return dashboardQueryRepository.getOccupancyMetrics(from, to);
    }
}
