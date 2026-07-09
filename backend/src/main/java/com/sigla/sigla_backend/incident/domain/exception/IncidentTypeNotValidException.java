package com.sigla.sigla_backend.incident.domain.exception;

import java.util.UUID;

public class IncidentTypeNotValidException extends RuntimeException {

    public IncidentTypeNotValidException(UUID id) {
        super("El tipo de incidencia indicado no existe: " + id);
    }
}
