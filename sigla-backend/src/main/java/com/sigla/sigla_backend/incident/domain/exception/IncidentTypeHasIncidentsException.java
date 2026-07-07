package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentTypeHasIncidentsException extends RuntimeException {

    public IncidentTypeHasIncidentsException(String id) {
        super("No se puede eliminar el tipo de incidencia porque tiene incidencias asociadas: " + id);
    }
}
