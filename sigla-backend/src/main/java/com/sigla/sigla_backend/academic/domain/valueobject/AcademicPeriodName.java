package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;

public record AcademicPeriodName(String value) {

    private static final int MAX_LENGTH = 120;

    public AcademicPeriodName {
        value = normalize(value);

        if (value.isBlank()) {
            throw new IllegalArgumentException("El nombre del periodo academico es obligatorio");
        }

        if (value.length() > MAX_LENGTH) {
            throw new IllegalArgumentException("El nombre del periodo academico no debe superar " + MAX_LENGTH + " caracteres");
        }
    }

    public static AcademicPeriodName of(String value) {
        return new AcademicPeriodName(value);
    }

    private static String normalize(String value) {
        return Objects.requireNonNull(value, "El nombre del periodo academico es obligatorio").trim();
    }
}
