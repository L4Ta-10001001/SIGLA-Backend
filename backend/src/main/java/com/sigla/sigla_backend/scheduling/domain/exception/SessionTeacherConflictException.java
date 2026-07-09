package com.sigla.sigla_backend.scheduling.domain.exception;

public class SessionTeacherConflictException extends RuntimeException {

    public SessionTeacherConflictException() {
        super("El docente ya tiene una sesion registrada en el horario indicado");
    }
}
