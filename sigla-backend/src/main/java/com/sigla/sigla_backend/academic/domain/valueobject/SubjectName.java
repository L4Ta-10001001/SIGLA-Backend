package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;

public record SubjectName(String value) {

    private static final int MAX_LENGTH = 150;

    public SubjectName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre de la materia es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El nombre de la materia no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static SubjectName of(String value) {
        return new SubjectName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El nombre de la materia es obligatorio").trim();
    }
}
