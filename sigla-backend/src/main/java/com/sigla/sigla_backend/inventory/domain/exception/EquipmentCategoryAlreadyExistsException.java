package com.sigla.sigla_backend.inventory.domain.exception;

public class EquipmentCategoryAlreadyExistsException extends RuntimeException {

    public EquipmentCategoryAlreadyExistsException(String name) {
        super("Ya existe una categoria de equipo con el nombre: " + name);
    }
}
