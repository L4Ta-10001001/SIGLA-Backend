package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryCategoryAlreadyExistsException extends RuntimeException {
    public LaboratoryCategoryAlreadyExistsException(String name) {
        super("Ya existe una categoria de laboratorio con el nombre: " + name);
    }
}
