package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryHasSchedulesException extends RuntimeException {
    public LaboratoryHasSchedulesException(String id) {
        super("No se puede eliminar el laboratorio porque tiene horarios o sesiones asociadas: " + id);
    }
}
