package com.sigla.sigla_backend.inventory.domain.exception;

public class EquipmentNotFoundException extends RuntimeException {

    public EquipmentNotFoundException(String id) {
        super("No se encontro el equipo con identificador: " + id);
    }
}
