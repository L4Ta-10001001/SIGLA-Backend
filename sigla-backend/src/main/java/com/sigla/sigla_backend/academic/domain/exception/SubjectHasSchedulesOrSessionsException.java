package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class SubjectHasSchedulesOrSessionsException extends RuntimeException {

    public SubjectHasSchedulesOrSessionsException(UUID id) {
        super("No se puede eliminar la materia porque tiene horarios o sesiones asociadas: " + id);
    }
}
