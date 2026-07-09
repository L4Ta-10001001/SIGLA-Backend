package com.sigla.sigla_backend.incident.domain.exception;

import java.util.UUID;

public class WorkstationNotValidException extends RuntimeException {

    public WorkstationNotValidException(UUID id) {
        super("El puesto de trabajo indicado no existe: " + id);
    }
}
