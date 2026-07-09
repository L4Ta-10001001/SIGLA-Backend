package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record AcademicProgramId(UUID value) {

    public AcademicProgramId {
        value = Objects.requireNonNull(value, "El identificador de la carrera es obligatorio");
    }

    public static AcademicProgramId newId() {
        return new AcademicProgramId(UUID.randomUUID());
    }

    public static AcademicProgramId from(UUID value) {
        return new AcademicProgramId(value);
    }
}
