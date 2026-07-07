package com.sigla.sigla_backend.inventory.domain.exception;

import java.util.UUID;

public class LaboratoryNotValidException extends RuntimeException {

    public LaboratoryNotValidException(UUID laboratoryId) {
        super("El laboratorio indicado no existe: " + laboratoryId);
    }
}
