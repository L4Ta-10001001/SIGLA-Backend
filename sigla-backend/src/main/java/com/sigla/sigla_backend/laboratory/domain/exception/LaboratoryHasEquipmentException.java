package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryHasEquipmentException extends RuntimeException {

    public LaboratoryHasEquipmentException(String id) {
        super("No se puede eliminar el laboratorio porque tiene equipos registrados: " + id);
    }
}
