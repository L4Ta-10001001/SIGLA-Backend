package com.sigla.sigla_backend.laboratory.domain.exception;

public class BuildingAlreadyExistsException extends RuntimeException {
    public BuildingAlreadyExistsException(String name) {
        super("Ya existe un edificio con el nombre: " + name);
    }
}
