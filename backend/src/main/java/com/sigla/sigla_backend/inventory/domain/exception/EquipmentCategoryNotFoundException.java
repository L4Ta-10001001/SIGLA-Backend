package com.sigla.sigla_backend.inventory.domain.exception;

public class EquipmentCategoryNotFoundException extends RuntimeException {

    public EquipmentCategoryNotFoundException(String id) {
        super("No se encontro la categoria de equipo con identificador: " + id);
    }
}
