package com.sigla.sigla_backend.inventory.application.equipmentcategory.command;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;

import java.util.UUID;

public record UpdateEquipmentCategoryCommand(
        UUID id,
        String name,
        String description,
        EquipmentCategoryType type,
        boolean supportsSoftware
) {}
