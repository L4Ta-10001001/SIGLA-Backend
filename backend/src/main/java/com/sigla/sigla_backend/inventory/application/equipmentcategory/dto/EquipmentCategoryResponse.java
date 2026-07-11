package com.sigla.sigla_backend.inventory.application.equipmentcategory.dto;

import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategory;
import com.sigla.sigla_backend.inventory.domain.model.EquipmentCategoryType;

import java.time.Instant;
import java.util.UUID;

public record EquipmentCategoryResponse(
        UUID id,
        String name,
        String description,
        EquipmentCategoryType type,
        boolean supportsSoftware,
        Instant createdAt,
        Instant updatedAt
) {
    public static EquipmentCategoryResponse from(EquipmentCategory category) {
        return new EquipmentCategoryResponse(
                category.id().value(),
                category.name().value(),
                category.description().value(),
                category.type(),
                category.supportsSoftware(),
                category.createdAt().value(),
                category.updatedAt().value()
        );
    }
}
