package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record FacultyId(UUID value) {

    public FacultyId {
        value = Objects.requireNonNull(value, "El identificador de la facultad es obligatorio");
    }

    public static FacultyId newId() {
        return new FacultyId(UUID.randomUUID());
    }

    public static FacultyId from(UUID value) {
        return new FacultyId(value);
    }
}
