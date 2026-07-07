package com.sigla.sigla_backend.inventory.domain.exception;

public class WorkstationNotFoundException extends RuntimeException {

    public WorkstationNotFoundException(String id) {
        super("No se encontro el puesto de trabajo con identificador: " + id);
    }
}
