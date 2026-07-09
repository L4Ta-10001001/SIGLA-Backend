package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;

public record AcademicProgramName(String value) {

    private static final int MAX_LENGTH = 150;

    public AcademicProgramName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre de la carrera es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El nombre de la carrera no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static AcademicProgramName of(String value) {
        return new AcademicProgramName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El nombre de la carrera es obligatorio").trim();
    }
}
