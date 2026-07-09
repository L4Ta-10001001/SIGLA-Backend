package com.sigla.sigla_backend.dashboard.application.usecase;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardSessionTodayResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class ListTodaySessionsUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;
    private final Clock clock;

    public ListTodaySessionsUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
        this.clock = Clock.systemDefaultZone();
    }

    public List<DashboardSessionTodayResponse> execute() {
        return dashboardQueryRepository.getSessionsToday(LocalDate.now(clock));
    }
}
