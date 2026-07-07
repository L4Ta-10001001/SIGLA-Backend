package com.sigla.sigla_backend.inventory.application.equipmentcategory.command;

public record CreateEquipmentCategoryCommand(
        String name,
        String description
) {}
