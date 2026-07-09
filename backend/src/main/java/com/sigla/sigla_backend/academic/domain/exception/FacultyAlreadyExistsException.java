package com.sigla.sigla_backend.academic.domain.exception;

public class FacultyAlreadyExistsException extends RuntimeException {

    public FacultyAlreadyExistsException(String name) {
        super("Ya existe una facultad con el nombre: " + name);
    }
}
