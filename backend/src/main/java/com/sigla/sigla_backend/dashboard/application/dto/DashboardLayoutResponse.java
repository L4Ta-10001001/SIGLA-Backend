package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.List;
import java.util.UUID;

public record DashboardLayoutResponse(
        UUID laboratoryId,
        String laboratoryName,
        String laboratoryCode,
        int rows,
        int columns,
        List<DashboardWorkstationLayoutItemResponse> workstations) {
}
