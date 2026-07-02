package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.UUID;

public record LaboratoryId(UUID value) {

    public LaboratoryId {
        if (value == null) throw new IllegalArgumentException("El identificador del laboratorio es obligatorio");
    }

    public static LaboratoryId generate() {
        return new LaboratoryId(UUID.randomUUID());
    }

    public static LaboratoryId of(UUID value) {
        return new LaboratoryId(value);
    }
}
