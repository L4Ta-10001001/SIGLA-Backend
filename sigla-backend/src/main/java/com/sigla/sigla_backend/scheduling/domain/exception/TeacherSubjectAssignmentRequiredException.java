package com.sigla.sigla_backend.scheduling.domain.exception;

public class TeacherSubjectAssignmentRequiredException extends RuntimeException {

    public TeacherSubjectAssignmentRequiredException() {
        super("Debe existir una asignacion activa entre el docente y la materia");
    }
}
