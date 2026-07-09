package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentTypeAlreadyExistsException extends RuntimeException {

    public IncidentTypeAlreadyExistsException(String name) {
        super("Ya existe un tipo de incidencia con el nombre: " + name);
    }
}
