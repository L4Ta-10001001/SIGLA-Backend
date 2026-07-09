package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class LaboratoryNotActiveException extends RuntimeException {

    public LaboratoryNotActiveException(UUID id) {
        super("El laboratorio no existe o no se encuentra activo: " + id);
    }
}
