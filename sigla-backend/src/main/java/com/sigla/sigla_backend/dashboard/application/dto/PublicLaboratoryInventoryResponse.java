package com.sigla.sigla_backend.dashboard.application.dto;

import java.util.List;
import java.util.UUID;

public record PublicLaboratoryInventoryResponse(
        UUID laboratoryId,
        int totalWorkstations,
        int availableWorkstations,
        int underMaintenanceWorkstations,
        int outOfServiceWorkstations,
        int totalEquipment,
        int operationalEquipment,
        int underMaintenanceEquipment,
        List<PublicWorkstationItemResponse> workstations,
        List<PublicEquipmentItemResponse> devices) {
}
