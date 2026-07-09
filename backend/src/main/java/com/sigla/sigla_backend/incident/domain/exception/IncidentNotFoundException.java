package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentNotFoundException extends RuntimeException {

    public IncidentNotFoundException(String id) {
        super("No se encontro la incidencia con identificador: " + id);
    }
}
