package com.sigla.sigla_backend.laboratory.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record BuildingId(UUID value) {

    public BuildingId {
        Objects.requireNonNull(value, "El identificador del edificio es obligatorio");
    }

    public static BuildingId generate() {
        return new BuildingId(UUID.randomUUID());
    }

    public static BuildingId of(UUID value) {
        return new BuildingId(value);
    }
}
