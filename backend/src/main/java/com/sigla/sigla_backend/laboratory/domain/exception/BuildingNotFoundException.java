package com.sigla.sigla_backend.laboratory.domain.exception;

public class BuildingNotFoundException extends RuntimeException {
    public BuildingNotFoundException(String id) {
        super("No se encontro el edificio con id: " + id);
    }
}
