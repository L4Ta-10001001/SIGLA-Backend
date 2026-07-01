package com.sigla.sigla_backend.academic.domain.exception;

public class TeacherSubjectAssignmentAlreadyExistsException extends RuntimeException {

    public TeacherSubjectAssignmentAlreadyExistsException() {
        super("Ya existe una asignacion entre el docente y la materia");
    }
}
