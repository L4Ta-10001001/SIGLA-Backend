package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryHasWorkstationsException extends RuntimeException {

    public LaboratoryHasWorkstationsException(String id) {
        super("No se puede eliminar el laboratorio porque tiene puestos de trabajo registrados: " + id);
    }
}
