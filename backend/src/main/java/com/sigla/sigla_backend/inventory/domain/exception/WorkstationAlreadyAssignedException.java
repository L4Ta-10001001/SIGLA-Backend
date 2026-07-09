package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class WorkstationAlreadyAssignedException extends RuntimeException {

    public WorkstationAlreadyAssignedException(UUID workstationId) {
        super("El puesto de trabajo ya tiene un equipo asociado: " + workstationId);
    }
}
