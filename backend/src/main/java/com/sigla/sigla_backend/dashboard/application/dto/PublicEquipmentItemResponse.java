package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.UUID;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;

public record PublicEquipmentItemResponse(
        UUID id,
        UUID categoryId,
        String code,
        String name,
        EquipmentStatus status) {
}
