package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class SubjectNotFoundException extends RuntimeException {

    public SubjectNotFoundException(UUID id) {
        super("No se encontro la materia con id: " + id);
    }
}
