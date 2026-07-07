package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentTypeNotFoundException extends RuntimeException {

    public IncidentTypeNotFoundException(String id) {
        super("No se encontro el tipo de incidencia con identificador: " + id);
    }
}
