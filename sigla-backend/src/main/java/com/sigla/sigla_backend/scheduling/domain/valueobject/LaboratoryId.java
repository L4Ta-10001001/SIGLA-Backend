package com.sigla.sigla_backend.scheduling.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record LaboratoryId(UUID value) {

    public LaboratoryId {
        value = Objects.requireNonNull(value, "El identificador del laboratorio es obligatorio");
    }

    public static LaboratoryId from(UUID value) {
        return new LaboratoryId(value);
    }
}
