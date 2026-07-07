package com.sigla.sigla_backend.incident.domain.exception;

import com.sigla.sigla_backend.incident.domain.model.IncidentStatus;

public class InvalidIncidentStatusTransitionException extends RuntimeException {

    public InvalidIncidentStatusTransitionException(IncidentStatus currentStatus, IncidentStatus newStatus) {
        super("No se puede cambiar la incidencia de " + currentStatus + " a " + newStatus);
    }
}
