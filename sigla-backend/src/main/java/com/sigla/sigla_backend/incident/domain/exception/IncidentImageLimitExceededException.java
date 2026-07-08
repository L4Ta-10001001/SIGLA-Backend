package com.sigla.sigla_backend.incident.domain.exception;

public class IncidentImageLimitExceededException extends RuntimeException {

    public IncidentImageLimitExceededException(String message) {
        super(message);
    }
}
