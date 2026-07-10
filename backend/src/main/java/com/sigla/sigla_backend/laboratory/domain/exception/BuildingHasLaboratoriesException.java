package com.sigla.sigla_backend.laboratory.domain.exception;

public class BuildingHasLaboratoriesException extends RuntimeException {
    public BuildingHasLaboratoriesException(String id) {
        super("No se puede eliminar el edificio porque tiene laboratorios asociados: " + id);
    }
}
