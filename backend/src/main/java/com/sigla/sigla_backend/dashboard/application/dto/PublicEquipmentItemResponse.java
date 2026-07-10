package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.List;
import java.util.UUID;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentStatus;

public record PublicEquipmentItemResponse(
        UUID id,
        UUID laboratoryId,
        UUID workstationId,
        UUID categoryId,
        String categoryName,
        String code,
        String name,
        EquipmentStatus status,
        List<PublicInstalledSoftwareResponse> installedSoftware) {
}
