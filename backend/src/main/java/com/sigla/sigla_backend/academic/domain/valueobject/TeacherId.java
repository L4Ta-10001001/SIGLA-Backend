package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record TeacherId(UUID value) {

    public TeacherId {
        value = Objects.requireNonNull(value, "El identificador del docente es obligatorio");
    }

    public static TeacherId from(UUID value) {
        return new TeacherId(value);
    }
}
