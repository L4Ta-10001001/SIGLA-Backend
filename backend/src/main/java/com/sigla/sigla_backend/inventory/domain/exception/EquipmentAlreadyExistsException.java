package com.sigla.sigla_backend.inventory.domain.exception;

public class EquipmentAlreadyExistsException extends RuntimeException {

    public EquipmentAlreadyExistsException(String code) {
        super("Ya existe un equipo con el codigo: " + code);
    }
}
