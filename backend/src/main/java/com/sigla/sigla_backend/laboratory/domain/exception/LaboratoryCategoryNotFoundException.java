package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryCategoryNotFoundException extends RuntimeException {
    public LaboratoryCategoryNotFoundException(String id) {
        super("No se encontro la categoria de laboratorio con id: " + id);
    }
}
