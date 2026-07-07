package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.UUID;

public record EquipmentId(UUID value) {

    public EquipmentId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del equipo es obligatorio");
        }
    }

    public static EquipmentId generate() {
        return new EquipmentId(UUID.randomUUID());
    }

    public static EquipmentId of(UUID value) {
        return new EquipmentId(value);
    }
}
