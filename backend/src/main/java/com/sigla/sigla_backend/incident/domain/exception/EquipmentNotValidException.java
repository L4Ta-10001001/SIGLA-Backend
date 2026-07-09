package com.sigla.sigla_backend.incident.domain.exception;

import java.util.UUID;

public class EquipmentNotValidException extends RuntimeException {

    public EquipmentNotValidException(UUID id) {
        super("El equipo indicado no existe: " + id);
    }
}
