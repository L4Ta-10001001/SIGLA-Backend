package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.Clock;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardSummaryResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class GetDashboardSummaryUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;
    private final Clock clock;

    public GetDashboardSummaryUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
        this.clock = Clock.systemDefaultZone();
    }

    public DashboardSummaryResponse execute() {
        return dashboardQueryRepository.getSummary(LocalDate.now(clock));
    }
}
