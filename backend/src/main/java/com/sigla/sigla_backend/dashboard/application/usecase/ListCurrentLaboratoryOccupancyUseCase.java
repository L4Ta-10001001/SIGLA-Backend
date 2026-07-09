package com.sigla.sigla_backend.dashboard.application.usecase;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardOccupancyItemResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class ListCurrentLaboratoryOccupancyUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;

    public ListCurrentLaboratoryOccupancyUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
    }

    public List<DashboardOccupancyItemResponse> execute() {
        return dashboardQueryRepository.getCurrentLaboratoryOccupancy();
    }
}
