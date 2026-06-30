package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record AcademicPeriodId(UUID value) {

    public AcademicPeriodId {
        value = Objects.requireNonNull(value, "El identificador del periodo academico es obligatorio");
    }

    public static AcademicPeriodId newId() {
        return new AcademicPeriodId(UUID.randomUUID());
    }

    public static AcademicPeriodId from(UUID value) {
        return new AcademicPeriodId(value);
    }
}
