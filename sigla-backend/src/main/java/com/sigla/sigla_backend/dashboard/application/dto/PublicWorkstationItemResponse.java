package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;

public record PublicWorkstationItemResponse(
        UUID id,
        UUID laboratoryId,
        String code,
        int rowNumber,
        int columnNumber,
        WorkstationStatus status,
        PublicEquipmentItemResponse equipment) {
}
