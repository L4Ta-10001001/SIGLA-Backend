package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;

public record FacultyName(String value) {

    private static final int MAX_LENGTH = 150;

    public FacultyName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre de la facultad es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El nombre de la facultad no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static FacultyName of(String value) {
        return new FacultyName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El nombre de la facultad es obligatorio").trim();
    }
}
