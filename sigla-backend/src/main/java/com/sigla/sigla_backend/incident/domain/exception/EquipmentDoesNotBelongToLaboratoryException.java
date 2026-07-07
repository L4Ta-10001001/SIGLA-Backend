package com.sigla.sigla_backend.incident.domain.exception;

import java.util.UUID;

public class EquipmentDoesNotBelongToLaboratoryException extends RuntimeException {

    public EquipmentDoesNotBelongToLaboratoryException(UUID equipmentId, UUID laboratoryId) {
        super("El equipo " + equipmentId + " no pertenece al laboratorio " + laboratoryId);
    }
}
