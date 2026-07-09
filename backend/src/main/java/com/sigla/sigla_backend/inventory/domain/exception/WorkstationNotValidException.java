package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class WorkstationNotValidException extends RuntimeException {

    public WorkstationNotValidException(UUID workstationId) {
        super("El puesto de trabajo indicado no existe: " + workstationId);
    }
}
