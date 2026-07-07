package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentAlreadyExistsException extends RuntimeException {

    public IncidentAlreadyExistsException(String code) {
        super("Ya existe una incidencia con el codigo: " + code);
    }
}
