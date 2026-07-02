package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryCodeAlreadyExistsException extends RuntimeException {
    public LaboratoryCodeAlreadyExistsException(String code) {
        super("Ya existe un laboratorio con el codigo: " + code);
    }
}
