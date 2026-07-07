package com.sigla.sigla_backend.inventory.domain.valueobject;

import java.util.UUID;

public record LaboratoryId(UUID value) {

    public LaboratoryId {
        if (value == null) {
            throw new IllegalArgumentException("El identificador del laboratorio es obligatorio");
        }
    }

    public static LaboratoryId of(UUID value) {
        return new LaboratoryId(value);
    }
}
