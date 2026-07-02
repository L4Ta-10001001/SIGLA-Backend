package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryNotFoundException extends RuntimeException {
    public LaboratoryNotFoundException(String id) {
        super("No se encontro el laboratorio con id: " + id);
    }
}
