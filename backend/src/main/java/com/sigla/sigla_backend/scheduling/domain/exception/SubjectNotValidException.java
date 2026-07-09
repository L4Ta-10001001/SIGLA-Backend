package com.sigla.sigla_backend.scheduling.domain.exception;

import java.util.UUID;

public class SubjectNotValidException extends RuntimeException {

    public SubjectNotValidException(UUID subjectId) {
        super("La materia no existe: " + subjectId);
    }
}
