package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Locale;
import java.util.Objects;

public enum AcademicPeriodStatus {
    ACTIVE,
    CLOSED;

    public static AcademicPeriodStatus from(String value) {
        var normalizedValue = Objects.requireNonNull(value, "El estado del periodo academico es obligatorio")
            .trim()
            .toUpperCase(Locale.ROOT);

        try {
            return AcademicPeriodStatus.valueOf(normalizedValue);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("El estado del periodo academico debe ser ACTIVE o CLOSED");
        }
    }
}
