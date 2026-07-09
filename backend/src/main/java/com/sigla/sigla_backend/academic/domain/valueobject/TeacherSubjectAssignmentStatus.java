package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Locale;
import java.util.Objects;

public enum TeacherSubjectAssignmentStatus {
    ACTIVE,
    INACTIVE;

    public static TeacherSubjectAssignmentStatus from(String value) {
        var normalizedValue = Objects.requireNonNull(value, "El estado de la asignacion docente-materia es obligatorio")
            .trim()
            .toUpperCase(Locale.ROOT);

        try {
            return TeacherSubjectAssignmentStatus.valueOf(normalizedValue);
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("El estado de la asignacion docente-materia debe ser ACTIVE o INACTIVE");
        }
    }
}
