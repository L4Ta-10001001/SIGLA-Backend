package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record LaboratoryCategoryId(UUID value) {

    public LaboratoryCategoryId {
        Objects.requireNonNull(value, "El identificador de la categoria de laboratorio es obligatorio");
    }

    public static LaboratoryCategoryId generate() {
        return new LaboratoryCategoryId(UUID.randomUUID());
    }

    public static LaboratoryCategoryId of(UUID value) {
        return new LaboratoryCategoryId(value);
    }
}
