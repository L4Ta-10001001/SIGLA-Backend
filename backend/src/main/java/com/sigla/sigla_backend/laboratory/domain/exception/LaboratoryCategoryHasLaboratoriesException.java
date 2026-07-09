package com.sigla.sigla_backend.laboratory.domain.exception;

public class LaboratoryCategoryHasLaboratoriesException extends RuntimeException {
    public LaboratoryCategoryHasLaboratoriesException(String id) {
        super("No se puede eliminar la categoria de laboratorio porque tiene laboratorios asociados: " + id);
    }
}
