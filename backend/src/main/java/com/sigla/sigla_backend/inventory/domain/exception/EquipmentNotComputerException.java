package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class EquipmentNotComputerException extends RuntimeException {

    public EquipmentNotComputerException(UUID equipmentId) {
        super("Solo se puede registrar software instalado en equipos cuya categoria soporte software: " + equipmentId);
    }
}
