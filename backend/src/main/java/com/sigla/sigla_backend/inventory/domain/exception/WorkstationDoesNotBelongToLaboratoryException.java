package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class WorkstationDoesNotBelongToLaboratoryException extends RuntimeException {

    public WorkstationDoesNotBelongToLaboratoryException(UUID workstationId, UUID laboratoryId) {
        super("El puesto de trabajo " + workstationId + " no pertenece al laboratorio " + laboratoryId);
    }
}
