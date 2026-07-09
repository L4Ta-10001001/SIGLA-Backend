package com.sigla.sigla_backend.scheduling.domain.exception;

public class SessionLaboratoryConflictException extends RuntimeException {

    public SessionLaboratoryConflictException() {
        super("El laboratorio ya tiene una sesion registrada en el horario indicado");
    }
}
