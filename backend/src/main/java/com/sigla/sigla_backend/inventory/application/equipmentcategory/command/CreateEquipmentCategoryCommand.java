package com.sigla.sigla_backend.inventory.application.equipmentcategory.command;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;

public record CreateEquipmentCategoryCommand(
        String name,
        String description,
        EquipmentCategoryType type,
        boolean supportsSoftware
) {}
