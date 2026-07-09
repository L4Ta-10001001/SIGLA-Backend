package com.sigla.sigla_backend.academic.domain.exception;

public class AcademicProgramAlreadyExistsException extends RuntimeException {

    public AcademicProgramAlreadyExistsException(String name) {
        super("Ya existe una carrera con el nombre: " + name);
    }
}
