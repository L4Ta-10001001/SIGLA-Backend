package com.sigla.sigla_backend.dashboard.application.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.dashboard.application.dto.DashboardLayoutResponse;
import com.sigla.sigla_backend.dashboard.application.query.DashboardQueryRepository;

@Service
public class GetLaboratoryLayoutUseCase {

    private final DashboardQueryRepository dashboardQueryRepository;

    public GetLaboratoryLayoutUseCase(DashboardQueryRepository dashboardQueryRepository) {
        this.dashboardQueryRepository = dashboardQueryRepository;
    }

    public DashboardLayoutResponse execute(UUID laboratoryId) {
        return dashboardQueryRepository.getLaboratoryLayout(laboratoryId);
    }
}
