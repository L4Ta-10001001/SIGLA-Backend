package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentSolutionRequiredException extends RuntimeException {

    public IncidentSolutionRequiredException() {
        super("La solucion es obligatoria para marcar la incidencia como resuelta");
    }
}
