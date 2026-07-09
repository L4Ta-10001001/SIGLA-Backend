package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class TeacherSubjectAssignmentNotFoundException extends RuntimeException {

    public TeacherSubjectAssignmentNotFoundException(UUID id) {
        super("No se encontro la asignacion docente-materia con id: " + id);
    }
}
