package com.sigla.sigla_backend.inventory.application.equipment.dto;

import com.sigla.sigla_backend.inventory.domain.model.Equipment;
import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;

import java.time.Instant;
import java.util.UUID;

public record EquipmentResponse(
        UUID id,
        UUID laboratoryId,
        UUID workstationId,
        UUID categoryId,
        String code,
        String name,
        EquipmentStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static EquipmentResponse from(Equipment equipment) {
        return new EquipmentResponse(
                equipment.id().value(),
                equipment.laboratoryId().value(),
                equipment.workstationId().map(workstationId -> workstationId.value()).orElse(null),
                equipment.categoryId().value(),
                equipment.code().value(),
                equipment.name().value(),
                equipment.status(),
                equipment.createdAt().value(),
                equipment.updatedAt().value()
        );
    }
}
