package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class EquipmentCategoryNotValidException extends RuntimeException {

    public EquipmentCategoryNotValidException(UUID id) {
        super("La categoria de equipo indicada no existe: " + id);
    }
}
