package com.sigla.sigla_backend.inventory.application.equipmentcategory.command;

import java.util.UUID;

public record UpdateEquipmentCategoryCommand(
        UUID id,
        String name,
        String description
) {}
