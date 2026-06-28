package com.sigla.sigla_backend.academic.domain.exception;

import java.util.UUID;

public class FacultyNotFoundException extends RuntimeException {

    public FacultyNotFoundException(UUID facultyId) {
        super("No se encontro la facultad: " + facultyId);
    }
}
