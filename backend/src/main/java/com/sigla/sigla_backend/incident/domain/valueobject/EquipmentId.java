package com.sigla.sigla_backend.incident.domain.valueobject;

import java.util.UUID;

public record EquipmentId(UUID value) {

    public EquipmentId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del equipo es obligatorio");
        }
    }

    public static EquipmentId of(UUID value) {
        return new EquipmentId(value);
    }
}
