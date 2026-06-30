package com.sigla.sigla_backend.academic.domain.exception;

public class SubjectAlreadyExistsException extends RuntimeException {

    public SubjectAlreadyExistsException(String name) {
        super("Ya existe una materia con el nombre: " + name);
    }
}
