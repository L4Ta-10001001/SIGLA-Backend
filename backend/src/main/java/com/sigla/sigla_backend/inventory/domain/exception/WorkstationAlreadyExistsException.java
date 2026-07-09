package com.sigla.sigla_backend.inventory.domain.exception;

public class WorkstationAlreadyExistsException extends RuntimeException {

    public WorkstationAlreadyExistsException(String code) {
        super("Ya existe un puesto de trabajo con el codigo: " + code);
    }
}
