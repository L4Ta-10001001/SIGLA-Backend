package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record SubjectId(UUID value) {

    public SubjectId {
        value = Objects.requireNonNull(value, "El identificador de la materia es obligatorio");
    }

    public static SubjectId newId() {
        return new SubjectId(UUID.randomUUID());
    }

    public static SubjectId from(UUID value) {
        return new SubjectId(value);
    }
}
