package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;

public record DashboardWorkstationLayoutItemResponse(
        UUID id,
        String code,
        int row,
        int column,
        WorkstationStatus status,
        long equipmentCount) {
}
