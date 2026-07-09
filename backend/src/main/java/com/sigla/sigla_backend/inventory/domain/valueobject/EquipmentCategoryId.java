package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.UUID;

public record EquipmentCategoryId(UUID value) {

    public EquipmentCategoryId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador de la categoria de equipo es obligatorio");
        }
    }

    public static EquipmentCategoryId generate() {
        return new EquipmentCategoryId(UUID.randomUUID());
    }

    public static EquipmentCategoryId of(UUID value) {
        return new EquipmentCategoryId(value);
    }
}
