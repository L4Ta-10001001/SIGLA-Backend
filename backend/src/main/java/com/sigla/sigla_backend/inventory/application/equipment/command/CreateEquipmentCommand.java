package com.sigla.sigla_backend.inventory.application.equipment.command;

import java.util.UUID;

public record CreateEquipmentCommand(
        UUID laboratoryId,
        UUID workstationId,
        UUID categoryId,
        String code,
        String name
) {}
