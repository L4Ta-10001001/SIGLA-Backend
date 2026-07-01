package com.sigla.sigla_backend.academic.domain.valueobject;

import java.util.Objects;
import java.util.UUID;

public record TeacherSubjectAssignmentId(UUID value) {

    public TeacherSubjectAssignmentId {
        value = Objects.requireNonNull(value, "El identificador de la asignacion docente-materia es obligatorio");
    }

    public static TeacherSubjectAssignmentId newId() {
        return new TeacherSubjectAssignmentId(UUID.randomUUID());
    }

    public static TeacherSubjectAssignmentId from(UUID value) {
        return new TeacherSubjectAssignmentId(value);
    }
}
