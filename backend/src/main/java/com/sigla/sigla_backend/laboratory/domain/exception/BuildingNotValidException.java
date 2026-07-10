package com.sigla.sigla_backend.laboratory.domain.exception;

import java.util.UUID;

public class BuildingNotValidException extends RuntimeException {
    public BuildingNotValidException(UUID id) {
        super("El edificio no existe o no es valido: " + id);
    }
}
