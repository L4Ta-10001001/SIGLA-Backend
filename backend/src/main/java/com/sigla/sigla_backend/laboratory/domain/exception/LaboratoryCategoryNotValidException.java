package com.sigla.sigla_backend.laboratory.domain.exception;

import java.util.UUID;

public class LaboratoryCategoryNotValidException extends RuntimeException {
    public LaboratoryCategoryNotValidException(UUID id) {
        super("La categoria de laboratorio no existe o no es valida: " + id);
    }
}
