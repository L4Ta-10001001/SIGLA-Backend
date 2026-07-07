package com.sigla.sigla_backend.incident.domain.exception;

import java.util.UUID;

public class LaboratoryNotValidException extends RuntimeException {

    public LaboratoryNotValidException(UUID id) {
        super("El laboratorio indicado no existe: " + id);
    }
}
