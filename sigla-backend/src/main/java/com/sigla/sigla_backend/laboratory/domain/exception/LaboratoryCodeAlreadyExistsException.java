package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryCodeAlreadyExistsException extends RuntimeException {
    public LaboratoryCodeAlreadyExistsException(String code) {
        super("Laboratory with code '" + code + "' already exists");
    }
}